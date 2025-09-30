package com.integration.votaqui.infra.user;

import com.integration.votaqui.core.user.UserEntity;
import com.integration.votaqui.infra.user.dto.request.LoginRequest;
import com.integration.votaqui.infra.user.dto.request.RegisterUserRequest;
import com.integration.votaqui.infra.user.dto.request.UpdateUserRequest;
import com.integration.votaqui.infra.user.dto.response.LoginResponse;
import com.integration.votaqui.infra.user.dto.response.UserResponse;
import com.integration.votaqui.core.user.CpfValidator;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/user")
@Tag(name = "User", description = "Endpoints para gerenciamento de usuários")
public class UserController {
    private static final Logger logger = LoggerFactory.getLogger(UserController.class);

    private UserService service;

    public UserController(UserService userService) {
        this.service = userService;
    }


    @Operation(summary = "Fazer autenticação no sistema, retorna token JWT")
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody @Valid LoginRequest request) {
        logger.info("Tentativa de login com email: {}", request.email());

        String token = service.authenticate(request.email(), request.password());

        logger.info("Login com o email {} realizado com sucesso", request.email());

        return ResponseEntity.ok(new LoginResponse(token));
    }


    @Operation(summary = "Fazer registro de usuários no sistema")
    @PostMapping("/register")
    public ResponseEntity<Void> register(@RequestBody @Valid RegisterUserRequest request) {
        logger.info("Tentativa de registro - Email: {}, Nome: {}, Username: {}",
                request.email(), request.name(), request.username());

        // ✅ validar CPF antes de criar a entidade
        if (!CpfValidator.isValidCPF(request.cpf())) {
            logger.warn("Tentativa de registro com CPF inválido: {}", request.cpf());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }

        UserEntity user = new UserEntity(
                null,
                request.name(),
                request.username(),
                request.email(),
                request.password(),
                request.cpf() // vai ser convertido para hash no setCpf
        );

        service.register(user);

        logger.info("Registro do usuário {} realizado com sucesso", request.username());

        return ResponseEntity.status(HttpStatus.CREATED).build();
    }


    @Operation(summary = "Listar todos os usuários do sistema")
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public ResponseEntity<List<UserResponse>> listAllUsers() {
        logger.info("Requisicao para listar todos os usuarios");

        List<UserEntity> users = service.findAll();

        List<UserResponse> userResponses = users.stream()
                .map(user -> new UserResponse(user.getId(), user.getName(), user.getUsername(),
                        user.getEmail(), user.getTypeUser()))
                .collect(Collectors.toList());

        logger.info("Retornando {} usuarios", userResponses.size());

        return ResponseEntity.ok(userResponses);
    }


    @Operation(summary = "Buscar um usuário pelo ID")
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> findUserById(@PathVariable Long id) {
        logger.info("Requisição para buscar usuário com ID {}", id);

        UserEntity user = service.findById(id);

        UserResponse response = new UserResponse(
                user.getId(),
                user.getName(),
                user.getUsername(),
                user.getEmail(),
                user.getTypeUser()
        );

        logger.info("Usuario com ID {} encontrado com sucesso", id);

        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Buscar um usuário pelo nome")
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/name/{userName}")
    public ResponseEntity<UserResponse> findByUserName(@PathVariable String userName){
        logger.info("Requisição para buscar usuário com o nome{}", userName);

        UserEntity user = service.findByUserName(userName);
        UserResponse response = new UserResponse(
                user.getId(),
                user.getName(),
                user.getUsername(),
                user.getEmail(),
                user.getTypeUser()
        );

        logger.info("Usuario com nome {} encontrado com sucesso", userName);

        return ResponseEntity.ok(response);
    }


    @Operation(summary = "Atualizar dados de um usuário")
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ResponseEntity<UserResponse> updateUser(
            @PathVariable Long id,
            @RequestBody @Valid UpdateUserRequest request) {

        logger.info("Requisição para atualizar usuário com ID {}", id);

        UserEntity user = service.findById(id);

        service.update(user, request);

        UserResponse response = new UserResponse(
                user.getId(),
                user.getName(),
                user.getUsername(),
                user.getEmail(),
                user.getTypeUser()
        );

        logger.info("Usuário com ID {} atualizado com sucesso", id);

        return ResponseEntity.ok(response);
    }

    @Operation(summary ="Deletar um usuário" )
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUserById(@PathVariable Long id) {
        logger.info("Requisição para deletar usuário com ID {}", id);

        service.delete(id);

        logger.info("Usuário com ID {} deletado com sucesso", id);

        return ResponseEntity.noContent().build();
    }

}
