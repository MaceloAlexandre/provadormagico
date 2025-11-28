package com.integration.provadormagico.infra.tryon;

import com.integration.provadormagico.infra.tryon.dto.response.TryOnHistoryResponse;
import com.integration.provadormagico.infra.tryon.dto.response.TryOnResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/tryon")
// ❌ REMOVA O @CrossOrigin DAQUI
public class TryOnController {

    private static final Logger logger = LoggerFactory.getLogger(TryOnController.class);
    private static final List<String> ALLOWED_TYPES = Arrays.asList(
            "image/jpeg", "image/jpg", "image/png", "image/webp"
    );
    private static final long MAX_FILE_SIZE = 10 * 1024 * 1024; // 10MB

    private final TryOnService tryOnService;

    public TryOnController(TryOnService tryOnService) {
        this.tryOnService = tryOnService;
    }

    @PostMapping(produces = "application/json")
    public ResponseEntity<TryOnResponse> tryOn(
            @AuthenticationPrincipal UserDetails userDetails,
            @RequestParam("dress") MultipartFile dress,
            @RequestParam("model") MultipartFile model
    ) {
        logger.info("=== Requisição POST /tryon recebida ===");

        try {
            if (userDetails == null) {
                logger.warn("Tentativa de acesso sem autenticação");
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body(new TryOnResponse("❌ Usuário não autenticado", null));
            }

            String validationError = validateFiles(dress, model);
            if (validationError != null) {
                logger.warn("Validação de arquivo falhou: {}", validationError);
                return ResponseEntity.badRequest()
                        .body(new TryOnResponse(validationError, null));
            }

            String username = userDetails.getUsername();
            logger.info("Processando try-on para usuário: {}", username);

            String url = tryOnService.processTryOn(username, dress, model);

            TryOnResponse response = new TryOnResponse("✅ Imagem gerada com sucesso!", url);
            logger.info("Try-on concluído com sucesso. URL: {}", url);

            return ResponseEntity.ok(response);

        } catch (IllegalStateException e) {
            logger.warn("Créditos insuficientes: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.PAYMENT_REQUIRED)
                    .body(new TryOnResponse("❌ " + e.getMessage(), null));

        } catch (Exception e) {
            logger.error("Erro ao processar try-on", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new TryOnResponse("❌ Erro ao processar imagem. Tente novamente.", null));
        }
    }

    @GetMapping("/history")
    public ResponseEntity<?> getUserHistory(@AuthenticationPrincipal UserDetails userDetails) {
        logger.info("=== Requisição GET /tryon/history recebida ===");

        try {
            if (userDetails == null) {
                logger.warn("Tentativa de acesso ao histórico sem autenticação");
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body(Map.of("message", "❌ Usuário não autenticado"));
            }

            String username = userDetails.getUsername();
            logger.info("Buscando histórico para usuário: {}", username);

            List<TryOnHistoryResponse> history = tryOnService.getUserHistory(username);

            logger.info("Histórico retornado com {} registros", history.size());
            return ResponseEntity.ok(history);

        } catch (Exception e) {
            logger.error("Erro ao buscar histórico", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("message", "❌ Erro ao buscar histórico"));
        }
    }

    private String validateFiles(MultipartFile dress, MultipartFile model) {
        if (dress == null || dress.isEmpty()) {
            return "❌ Imagem da roupa é obrigatória";
        }
        if (model == null || model.isEmpty()) {
            return "❌ Imagem da modelo é obrigatória";
        }

        if (!ALLOWED_TYPES.contains(dress.getContentType())) {
            return "❌ Formato da roupa inválido. Use JPG, PNG ou WEBP";
        }
        if (!ALLOWED_TYPES.contains(model.getContentType())) {
            return "❌ Formato da modelo inválido. Use JPG, PNG ou WEBP";
        }

        if (dress.getSize() > MAX_FILE_SIZE) {
            return "❌ Imagem da roupa muito grande (máx: 10MB)";
        }
        if (model.getSize() > MAX_FILE_SIZE) {
            return "❌ Imagem da modelo muito grande (máx: 10MB)";
        }

        return null;
    }
}