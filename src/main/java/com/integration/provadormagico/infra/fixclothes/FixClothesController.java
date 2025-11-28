package com.integration.provadormagico.infra.fixclothes;

import com.integration.provadormagico.infra.fixclothes.dto.response.FixClothesResponse;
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

@RestController
@RequestMapping("/fix-clothes")
public class FixClothesController {

    private static final Logger logger = LoggerFactory.getLogger(FixClothesController.class);
    private static final List<String> ALLOWED_TYPES = Arrays.asList(
            "image/jpeg", "image/jpg", "image/png", "image/webp"
    );
    private static final long MAX_FILE_SIZE = 10 * 1024 * 1024; // 10MB

    private final FixClothesService fixClothesService;

    public FixClothesController(FixClothesService fixClothesService) {
        this.fixClothesService = fixClothesService;
    }

    @PostMapping(produces = "application/json")
    public ResponseEntity<FixClothesResponse> fixClothes(
            @AuthenticationPrincipal UserDetails userDetails,
            @RequestParam("file") MultipartFile file
    ) {
        logger.info("=== Requisição POST /fix-clothes recebida ===");

        try {
            if (userDetails == null) {
                logger.warn("Tentativa de acesso sem autenticação");
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body(new FixClothesResponse("❌ Usuário não autenticado", null));
            }

            String validationError = validateFile(file);
            if (validationError != null) {
                logger.warn("Validação de arquivo falhou: {}", validationError);
                return ResponseEntity.badRequest()
                        .body(new FixClothesResponse(validationError, null));
            }

            String username = userDetails.getUsername();
            logger.info("Processando fix-clothes para usuário: {}", username);

            String url = fixClothesService.processFixClothes(username, file);

            FixClothesResponse response = new FixClothesResponse("✅ Roupa padronizada com sucesso!", url);
            logger.info("Fix-clothes concluído com sucesso. URL: {}", url);

            return ResponseEntity.ok(response);

        } catch (IllegalStateException e) {
            logger.warn("Créditos insuficientes: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.PAYMENT_REQUIRED)
                    .body(new FixClothesResponse("❌ " + e.getMessage(), null));

        } catch (Exception e) {
            logger.error("Erro ao processar fix-clothes", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new FixClothesResponse("❌ Erro ao processar imagem. Tente novamente.", null));
        }
    }

    private String validateFile(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            return "❌ Imagem da roupa é obrigatória";
        }

        if (!ALLOWED_TYPES.contains(file.getContentType())) {
            return "❌ Formato inválido. Use JPG, PNG ou WEBP";
        }

        if (file.getSize() > MAX_FILE_SIZE) {
            return "❌ Imagem muito grande (máx: 10MB)";
        }

        return null;
    }
}