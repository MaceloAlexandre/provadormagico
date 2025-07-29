package com.integration.daoshiStore.core.user;

import com.integration.daoshiStore.infra.user.dto.request.UpdateUserRequest;

import java.util.List;

public interface UserUseCase {
    void register(UserEntity userEntity);
    void update(UserEntity userEntity, UpdateUserRequest request);
    void delete(Long id);
    UserEntity findById(Long userId);
    UserEntity findByUserName(String userName);
    UserEntity findByEmail(String email);
    List<UserEntity> findAll();
    String authenticate(String username, String password);
}
