package com.integration.provadormagico.infra.tryon;

import com.integration.provadormagico.core.tryon.TryOnHistory;
import com.integration.provadormagico.core.user.UserEntity;
import com.integration.provadormagico.infra.tryon.dto.response.TryOnHistoryResponse;
import com.integration.provadormagico.infra.user.UserService;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
public class TryOnService {

    private final UserService userService;
    private final TryOnHistoryRepository historyRepository;
    private final RestTemplate restTemplate = new RestTemplate();

    public TryOnService(UserService userService, TryOnHistoryRepository historyRepository) {
        this.userService = userService;
        this.historyRepository = historyRepository;
    }

    public String processTryOn(String username, MultipartFile dress, MultipartFile model) throws Exception {
        UserEntity user = userService.findByUserName(username);

        // Verificar créditos
        if (!user.consumeCredit()) {
            throw new IllegalStateException("Créditos insuficientes");
        }
        userService.save(user);

        // Criar o body multipart usando LinkedMultiValueMap
        MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();

        // Adicionar arquivo dress
        body.add("dress", new MultipartInputStreamFileResource(
                dress.getInputStream(),
                dress.getOriginalFilename()
        ));

        // Adicionar arquivo model
        body.add("model", new MultipartInputStreamFileResource(
                model.getInputStream(),
                model.getOriginalFilename()
        ));

        // Configurar headers
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.MULTIPART_FORM_DATA);

        // Criar a requisição
        HttpEntity<MultiValueMap<String, Object>> requestEntity =
                new HttpEntity<>(body, headers);

        // Enviar requisição
        ResponseEntity<FastApiTryOnResponse> response = restTemplate.postForEntity(
                "http://localhost:8000/api/tryon",
                requestEntity,
                FastApiTryOnResponse.class
        );

        if (!response.getStatusCode().is2xxSuccessful() || response.getBody() == null) {
            throw new RuntimeException("Erro ao processar imagem no microserviço");
        }

        FastApiTryOnResponse apiResponse = response.getBody();

        if (apiResponse.output_path() == null) {
            throw new RuntimeException("Caminho da imagem não retornado pelo microserviço");
        }

        // O output_path já vem como /static/filename.png
        String outputUrl = apiResponse.output_path();

        // Salvar histórico
        historyRepository.save(new TryOnHistory(user, outputUrl));

        return outputUrl;
    }

    public List<TryOnHistoryResponse> getUserHistory(String username) {
        UserEntity user = userService.findByUserName(username);

        List<TryOnHistory> history = historyRepository.findByUserId(user.getId());

        return history.stream()
                .map(h -> new TryOnHistoryResponse(
                        h.getId(),
                        h.getResultImageUrl(),
                        h.getCreatedAt()
                ))
                .sorted((a, b) -> b.createdAt().compareTo(a.createdAt())) // Mais recente primeiro
                .toList();
    }

    // Record para mapear resposta do FastAPI
    private record FastApiTryOnResponse(String message, String output_path) {}

    // Classe auxiliar para enviar MultipartFile corretamente
    private static class MultipartInputStreamFileResource extends ByteArrayResource {

        private final String filename;

        public MultipartInputStreamFileResource(java.io.InputStream inputStream, String filename)
                throws java.io.IOException {
            super(inputStream.readAllBytes());
            this.filename = filename;
        }

        @Override
        public String getFilename() {
            return this.filename;
        }
    }
}