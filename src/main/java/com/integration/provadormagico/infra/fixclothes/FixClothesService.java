package com.integration.provadormagico.infra.fixclothes;

import com.integration.provadormagico.core.tryon.TryOnHistory;
import com.integration.provadormagico.core.user.UserEntity;
import com.integration.provadormagico.infra.tryon.TryOnHistoryRepository;
import com.integration.provadormagico.infra.user.UserService;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

@Service
public class FixClothesService {

    private final UserService userService;
    private final RestTemplate restTemplate = new RestTemplate();
    private final TryOnHistoryRepository historyRepository;


    public FixClothesService(UserService userService, TryOnHistoryRepository historyRepository) {
        this.historyRepository = historyRepository;
        this.userService = userService;
    }

    public String processFixClothes(String username, MultipartFile file) throws Exception {
        UserEntity user = userService.findByUserName(username);

        // Verificar créditos
        if (!user.consumeCredit()) {
            throw new IllegalStateException("Créditos insuficientes");
        }
        userService.save(user);

        // Criar o body multipart
        MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();
        body.add("file", new MultipartInputStreamFileResource(
                file.getInputStream(),
                file.getOriginalFilename()
        ));

        // Configurar headers
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.MULTIPART_FORM_DATA);

        // Criar a requisição
        HttpEntity<MultiValueMap<String, Object>> requestEntity =
                new HttpEntity<>(body, headers);

        // Enviar requisição para o microserviço FastAPI
        ResponseEntity<FastApiFixClothesResponse> response = restTemplate.postForEntity(
                "http://localhost:8000/api/fix-clothes",
                requestEntity,
                FastApiFixClothesResponse.class
        );

        if (!response.getStatusCode().is2xxSuccessful() || response.getBody() == null) {
            throw new RuntimeException("Erro ao processar imagem no microserviço");
        }

        FastApiFixClothesResponse apiResponse = response.getBody();

        if (apiResponse.output_path() == null) {
            throw new RuntimeException("Caminho da imagem não retornado pelo microserviço");
        }
        String outputUrl = apiResponse.output_path();

        // Salvar histórico
        historyRepository.save(new TryOnHistory(user, outputUrl));

        return outputUrl;
    }

    // Record para mapear resposta do FastAPI
    private record FastApiFixClothesResponse(String message, String output_path) {}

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