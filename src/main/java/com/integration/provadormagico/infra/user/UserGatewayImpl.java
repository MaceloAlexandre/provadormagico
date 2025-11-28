package com.integration.provadormagico.infra.user;

import com.integration.provadormagico.core.user.UserEntity;
import com.integration.provadormagico.core.user.UserGateway;
import com.integration.provadormagico.infra.user.dto.request.UpdateUserRequest;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class UserGatewayImpl implements UserGateway {
    private UserJpaRepository repository;

    public UserGatewayImpl(UserJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public Optional<UserEntity> findByUsername(String username) {
        return repository.findByUsername(username);
    }

    @Override
    public Optional<UserEntity> findByEmail(String email){
        return repository.findByEmail(email);
    }
    @Override
    public Optional<UserEntity> findById(Long id) {
        return repository.findById(id);
    }

    @Override
    public List<UserEntity> getAllUsers() {
        return repository.findAll();
    }

    @Override
    public void createUser(UserEntity userEntity) {
        repository.save(userEntity);
    }

    @Override
    public void updateUser(UserEntity userEntity, UpdateUserRequest request) {
        repository.save(userEntity);
    }

    @Override
    public void deleteUser(Long id) {
        repository.deleteById(id);
    }

    @Override
    public boolean existsByEmail(String email) {
        return repository.existsByEmail(email);
    }

    @Override
    public boolean existsByUsername(String username) {
        return repository.existsByUsername(username);
    }

    @Override
    public boolean existsByTelefone(String telefone){return repository.existsByTelefone(telefone);}

    @Override
    public UserEntity updateCredits(UserEntity user) {
        return repository.save(user);
    }

    public UserEntity save(UserEntity user) {
        return this.repository.save(user);
    }
}
