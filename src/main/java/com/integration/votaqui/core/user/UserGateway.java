package com.integration.votaqui.core.user;

import com.integration.votaqui.infra.user.dto.request.UpdateUserRequest;

import java.util.List;
import java.util.Optional;

public interface UserGateway {
    Optional<UserEntity> findByUsername(String username);
    Optional<UserEntity> findByEmail(String email);
    Optional<UserEntity> findById(Long id);
    List<UserEntity> getAllUsers();
    void createUser(UserEntity userEntity);
    void updateUser(UserEntity userEntity, UpdateUserRequest response);
    void deleteUser(Long id);
    boolean existsByEmail(String email);
    boolean existsByUsername(String username);
    boolean existsByCpf(String cpf);
}
