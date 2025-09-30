package com.integration.votaqui.core.user;

import jakarta.persistence.*;
import org.apache.catalina.User;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Entity
@Table(name = "users")
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String username;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false, unique = true)
    private String cpf;

    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UserType typeUser;

    public UserEntity() {
        this.typeUser = UserType.USER;
    }

    public UserEntity(Long id, String name, String username, String email, String password, String cpf) {
        this.id = id;
        this.name = name;
        this.username = username;
        this.email = email;
        this.cpf = cpf;
        this.password = password;
        this.typeUser = UserType.USER;
    }

    public void setCpf(String cpf) {
        if (!CpfValidator.isValidCPF(cpf)) {
            throw new IllegalArgumentException("CPF inválido!");
        }
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        this.cpf = encoder.encode(cpf);
    }

    public boolean isCpfMatching(String rawCpf) {
        if (!CpfValidator.isValidCPF(rawCpf)) {
            return false; // já barra de cara
        }
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        return encoder.matches(rawCpf, this.cpf);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public UserType getTypeUser() {
        return typeUser;
    }

    public void setTypeUser(UserType typeUser) {
        this.typeUser = typeUser;
    }

    public String getCpf(){
        return this.cpf;
    }
}
