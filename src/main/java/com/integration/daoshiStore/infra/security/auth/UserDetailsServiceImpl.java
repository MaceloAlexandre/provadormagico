package com.integration.daoshiStore.infra.security.auth;

import com.integration.daoshiStore.core.user.UserEntity;
import com.integration.daoshiStore.core.user.UserGateway;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {
    private final UserGateway userGateway;

    public UserDetailsServiceImpl(UserGateway userGateway) {
        this.userGateway = userGateway;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        System.out.println("Tentando carregar usuário com email: " + email);
        UserEntity entity = userGateway.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado com e-mail: " + email));

        return new UserDetailsImpl(entity);
    }
}
