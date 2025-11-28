package com.integration.provadormagico.infra.user;

import com.integration.provadormagico.core.user.UserEntity;
import com.integration.provadormagico.core.user.UserGateway;
import com.integration.provadormagico.core.user.UserUseCase;
import com.integration.provadormagico.core.user.exceptions.EmailExistException;
import com.integration.provadormagico.core.user.exceptions.TelefoneAlreadyExistsException;
import com.integration.provadormagico.core.user.exceptions.UserNotFoundException;
import com.integration.provadormagico.infra.security.auth.UserDetailsImpl;
import com.integration.provadormagico.infra.security.jwt.JwtService;
import com.integration.provadormagico.infra.user.dto.request.UpdateUserRequest;
import jakarta.transaction.Transactional;
import org.apache.logging.log4j.util.InternalException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService implements UserUseCase {
    private static final Logger logger = LoggerFactory.getLogger(UserService.class);

    private final UserGateway gateway;
    private final AuthenticationManager authenticationManager;
    private final PasswordEncoder encoder;
    private final JwtService jwtService;

    public UserService(UserGateway gateway, AuthenticationManager authenticationManager, PasswordEncoder encoder, JwtService jwtService) {
        this.gateway = gateway;
        this.authenticationManager = authenticationManager;
        this.encoder = encoder;
        this.jwtService = jwtService;
    }

    @Override
    public void register(UserEntity userEntity) {
        if (gateway.existsByEmail(userEntity.getEmail())) {
            throw new EmailExistException();
        }


        if (gateway.existsByTelefone(userEntity.getTelefone())) {
            throw new TelefoneAlreadyExistsException();
        }

        try {
            String hashedPassword = encoder.encode(userEntity.getPassword());
            userEntity.setPassword(hashedPassword);
            userEntity.addCredits(5); // 🎁 Créditos iniciais (opcional)
            gateway.createUser(userEntity);
        } catch (Exception e) {
            throw new InternalException("Erro interno na criação do usuário");
        }
    }

    public UserEntity save(UserEntity user) {
        return gateway.save(user);
    }

    @Override
    public void update(UserEntity userEntity, UpdateUserRequest request) {
        userEntity.setUsername(request.username());

        userEntity.setEmail(request.email());
        userEntity.setTypeUser(request.userType());
        gateway.updateUser(userEntity, request);
    }

    @Override
    public void delete(Long id) {
        Optional<UserEntity> optionalUser = gateway.findById(id);
        if (optionalUser.isEmpty()) {
            throw new UserNotFoundException("ID " + id);
        }
        gateway.deleteUser(id);
    }

    @Override
    public UserEntity findById(Long userId) {
        return gateway.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("ID " + userId));
    }

    @Override
    public UserEntity findByUserName(String userName){
        return gateway.findByUsername(userName)
                .orElseThrow(() -> new UserNotFoundException("Nome " + userName));
    }

    @Override
    public UserEntity findByEmail(String email){
        return gateway.findByEmail(email)
                .orElseThrow(() -> new UserNotFoundException("Email " + email));
    }

    @Override
    public List<UserEntity> findAll() {
        return gateway.getAllUsers();
    }

    @Override
    public String authenticate(String email, String password) {
        var emailPassword = new UsernamePasswordAuthenticationToken(email, password);
        var auth = this.authenticationManager.authenticate(emailPassword);
        return jwtService.generateToken((UserDetailsImpl) auth.getPrincipal());
    }

    // ---------------------------
    // 💰 CRÉDITOS
    // ---------------------------

    @Transactional
    public UserEntity addCredits(Long userId, int value) {
        UserEntity user = findById(userId);
        user.addCredits(value);
        return gateway.updateCredits(user); // <- cria este método no gateway
    }

    public Integer getCredits(Long userId) {
        UserEntity user = findById(userId);
        return user.getCredits();
    }

    @Transactional
    public boolean consumeCredit(Long userId) {
        UserEntity user = findById(userId);
        boolean success = user.consumeCredit();
        if (success) gateway.updateCredits(user);
        return success;
    }
}
