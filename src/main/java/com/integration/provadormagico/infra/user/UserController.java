package com.integration.provadormagico.infra.user;

import com.integration.provadormagico.core.user.UserEntity;
import com.integration.provadormagico.core.user.exceptions.EmailExistException;
import com.integration.provadormagico.core.user.exceptions.TelefoneAlreadyExistsException;
import com.integration.provadormagico.infra.security.auth.UserDetailsImpl;
import com.integration.provadormagico.infra.user.dto.request.LoginRequest;
import com.integration.provadormagico.infra.user.dto.request.RegisterUserRequest;
import com.integration.provadormagico.infra.user.dto.request.UpdateUserRequest;
import com.integration.provadormagico.infra.user.dto.response.LoginResponse;
import com.integration.provadormagico.infra.user.dto.response.UserResponse;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.apache.logging.log4j.util.InternalException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/user")
@Tag(name = "User", description = "Endpoints para gerenciamento de usuários e créditos")
public class UserController {

    private static final Logger logger = LoggerFactory.getLogger(UserController.class);
    private final UserService service;

    public UserController(UserService userService) {
        this.service = userService;
    }

    // ---------------------------
    // 🔐 Autenticação e Registro
    // ---------------------------

    @Operation(summary = "Fazer autenticação no sistema, retorna token JWT")
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody @Valid LoginRequest request) {
        logger.info("Tentativa de login com email: {}", request.email());
        String token = service.authenticate(request.email(), request.password());
        logger.info("Login bem-sucedido para: {}", request.email());
        return ResponseEntity.ok(new LoginResponse(token));
    }

    @Operation(summary = "Registrar novo usuário no sistema")
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody @Valid RegisterUserRequest request) {
        logger.info("Tentativa de registro - Email: {}, Nome: {}", request.email(), request.username());

        UserEntity user = new UserEntity(
                request.username(),
                request.email(),
                request.telefone(),
                request.password()

        );

        try {
            service.register(user);
            logger.info("Usuário {} registrado com sucesso", request.email());
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(Map.of(
                            "message", "Usuário criado com sucesso",
                            "initial_credits", user.getCredits()
                    ));
        } catch (EmailExistException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("error", "Email já em uso"));
        } catch (TelefoneAlreadyExistsException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("error", "Telefone já cadastrado"));
        } catch (InternalException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of("error", e.getMessage()));
        }
    }

    // ---------------------------
    // 👤 Consultas e Gestão
    // ---------------------------

    @Operation(summary = "Listar todos os usuários do sistema (ADMIN)")
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public ResponseEntity<List<UserResponse>> listAllUsers() {
        logger.info("Requisição para listar todos os usuários");
        List<UserEntity> users = service.findAll();

        List<UserResponse> userResponses = users.stream()
                .map(user -> new UserResponse(
                        user.getUsername(),
                        user.getEmail(),
                        user.getTelefone(),
                        user.getTypeUser(),
                        user.getCredits()
                ))
                .collect(Collectors.toList());

        logger.info("Retornando {} usuários", userResponses.size());
        return ResponseEntity.ok(userResponses);
    }

    @Operation(summary = "Buscar um usuário pelo ID")
    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> findUserById(@PathVariable Long id) {
        logger.info("Requisição para buscar usuário com ID {}", id);

        UserEntity user = service.findById(id);

        UserResponse response = new UserResponse(
                user.getUsername(),
                user.getEmail(),
                user.getTelefone(),
                user.getTypeUser(),
                user.getCredits()
        );

        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Atualizar dados de um usuário (ADMIN)")
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ResponseEntity<UserResponse> updateUser(
            @PathVariable Long id,
            @RequestBody @Valid UpdateUserRequest request) {

        logger.info("Requisição para atualizar usuário ID {}", id);
        UserEntity user = service.findById(id);
        service.update(user, request);

        UserResponse response = new UserResponse(
                user.getUsername(),
                user.getEmail(),
                user.getTelefone(),
                user.getTypeUser(),
                user.getCredits()
        );

        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Excluir usuário (ADMIN)")
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUserById(@PathVariable Long id) {
        logger.info("Deletando usuário ID {}", id);
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    // ---------------------------
    // 💰 Sistema de Créditos
    // ---------------------------

    @Operation(summary = "Adicionar créditos ao usuário (ADMIN)")
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/{id}/add-credits")
    public ResponseEntity<?> addCredits(@PathVariable Long id, @RequestParam int value) {
        logger.info("Adicionando {} créditos ao usuário {}", value, id);
        try {
            UserEntity updatedUser = service.addCredits(id, value);
            return ResponseEntity.ok(Map.of(
                    "message", "Créditos adicionados com sucesso",
                    "user_id", updatedUser.getId(),
                    "new_balance", updatedUser.getCredits()
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    @Operation(summary = "Consultar créditos do usuário autenticado")
    @GetMapping("/credits")
    public ResponseEntity<?> getCredits(@AuthenticationPrincipal UserDetailsImpl userDetails) {
        // Pega o usuário autenticado através do UserDetailsImpl
        Long userId = userDetails.getId();

        logger.info("Consultando créditos do usuário {}", userId);
        try {
            int credits = service.getCredits(userId);
            return ResponseEntity.ok(Map.of(
                    "user_id", userId,
                    "credits", credits
            ));
        } catch (Exception e) {
            logger.error("Erro ao consultar créditos do usuário {}", userId, e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    @Operation(summary = "Consumir 1 crédito (ex: ao usar o Try-On)")
    @PostMapping("/{id}/consume-credit")
    public ResponseEntity<?> consumeCredit(@PathVariable Long id) {
        logger.info("Tentativa de consumo de crédito pelo usuário {}", id);
        boolean success = service.consumeCredit(id);

        if (success) {
            int remaining = service.getCredits(id);
            return ResponseEntity.ok(Map.of(
                    "message", "Crédito consumido com sucesso",
                    "remaining_credits", remaining
            ));
        } else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("error", "Créditos insuficientes"));
        }
    }
}
