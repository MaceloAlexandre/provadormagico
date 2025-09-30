package com.integration.votaqui.infra.user;

import com.integration.votaqui.core.user.CpfValidator;
import com.integration.votaqui.core.user.UserEntity;
import com.integration.votaqui.core.user.UserGateway;
import com.integration.votaqui.core.user.UserUseCase;
import com.integration.votaqui.core.user.exceptions.CpfAlreadyExistsException;
import com.integration.votaqui.core.user.exceptions.EmailExistException;
import com.integration.votaqui.core.user.exceptions.UserNotFoundException;
import com.integration.votaqui.core.user.exceptions.UsernameExistException;
import com.integration.votaqui.infra.security.auth.UserDetailsImpl;
import com.integration.votaqui.infra.security.jwt.JwtService;
import com.integration.votaqui.infra.user.dto.request.UpdateUserRequest;
import org.apache.logging.log4j.util.InternalException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService implements UserUseCase {
    private static final Logger logger = LoggerFactory.getLogger(UserService.class);

    private UserGateway gateway;
    private AuthenticationManager authenticationManager;
    private PasswordEncoder encoder;
    private JwtService jwtService;

    public UserService(UserGateway gateway, AuthenticationManager authenticationManager, PasswordEncoder encoder, JwtService jwtService) {
        this.gateway = gateway;
        this.authenticationManager = authenticationManager;
        this.encoder = encoder;
        this.jwtService = jwtService;
    }

    @Override
    public void register(UserEntity userEntity) {
        if (gateway.existsByEmail(userEntity.getEmail())) {
            logger.warn("Esse username já está em uso: {}", userEntity.getEmail());
            throw new EmailExistException();
        }

        if (gateway.existsByUsername(userEntity.getUsername())){
            logger.warn("Esse username já está em uso: {}", userEntity.getUsername());
            throw new UsernameExistException();
        }

        if (gateway.existsByCpf(userEntity.getCpf())) {
            logger.warn("Tentativa de registro com CPF inválido: {}", userEntity.getCpf());
            throw new CpfAlreadyExistsException();
        }

        try {
            String hashedPassword = encoder.encode(userEntity.getPassword());
            userEntity.setPassword(hashedPassword);
            gateway.createUser(userEntity);
        } catch (Exception e) {
            logger.error("Um erro ocorreu ao tentar criar o usuário: {}", e.getMessage());
            throw new InternalException("Algum erro na criação do usuário");
        }
    }

    @Override
    public void update(UserEntity userEntity, UpdateUserRequest request) {
        userEntity.setName(request.name());
        userEntity.setUsername(request.username());
        userEntity.setEmail(request.email());
        userEntity.setTypeUser(request.userType());
        gateway.updateUser(userEntity, request);
    }

    @Override
    public void delete(Long id) {
        try {
            Optional<UserEntity> optionalUser = gateway.findById(id);
            if (optionalUser.isEmpty()) {
                throw new UserNotFoundException("ID " + id);
            }

            UserEntity user = optionalUser.get();

            gateway.deleteUser(user.getId());
        } catch (Exception e) {
            throw new InternalException("Algum erro na remoção do usuário");
        }
    }


    @Override
    public UserEntity findById(Long userId) {
        try {
            Optional<UserEntity> optionalUser = gateway.findById(userId);
            if (optionalUser.isEmpty()) {
                throw new UserNotFoundException("ID " + userId);
            }
            return optionalUser.get();
        } catch (Exception e) {
            throw new InternalException("Algum erro na busca pelo usuário");
        }
    }

    @Override
    public UserEntity findByUserName(String userName){
        try {
            Optional<UserEntity> optionalUser = gateway.findByUsername(userName);
            if (optionalUser.isEmpty()) {
                throw new UserNotFoundException("Nome " + userName);
            }
            return optionalUser.get();
        } catch (Exception e) {
            throw new InternalException("Algum erro na busca pelo usuário");
        }
    }

    @Override
    public UserEntity findByEmail(String email){
        try {
            Optional<UserEntity> optionalUser = gateway.findByEmail(email);
            if (optionalUser.isEmpty()) {
                throw new UserNotFoundException("Email " + email);
            }
            return optionalUser.get();
        } catch (Exception e) {
            throw new InternalException("Algum erro na busca pelo usuário");
        }

    }

    @Override
    public List<UserEntity> findAll() {
        return gateway.getAllUsers();

        //Alterei pra retorar a lista de usuarios, tava retornando list of() que dava vazio.
    }

    @Override
    public String authenticate(String email, String password) {
        var emailPassword = new UsernamePasswordAuthenticationToken(email, password);
        var auth = this.authenticationManager.authenticate(emailPassword);
        return jwtService.generateToken((UserDetailsImpl) auth.getPrincipal());
    }
}
