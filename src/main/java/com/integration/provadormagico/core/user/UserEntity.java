package com.integration.provadormagico.core.user;

import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String username;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String telefone;

    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UserType typeUser = UserType.USER;

    @Column(nullable = false)
    private Integer credits = 0; // saldo de créditos

    public UserEntity() {}

    public UserEntity(String username, String email, String telefone, String password) {
        this.username = username;
        this.email = email;
        this.telefone = telefone;
        this.password = password;
        this.typeUser = UserType.USER;
        this.credits = 0;
    }

    // Getters e setters padrão

    public Long getId() { return id; }
    public String getUsername() { return username; }
    public void setUsername(String name) { this.username = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getTelefone(){ return telefone; }
    public void setTelefone(String telefone){ this.telefone = telefone; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public UserType getTypeUser() { return typeUser; }
    public void setTypeUser(UserType typeUser) { this.typeUser = typeUser; }

    public Integer getCredits() { return credits; }

    // Lógica de crédito
    public void addCredits(int value) {
        this.credits += value;
    }

    public boolean consumeCredit() {
        if (this.credits <= 0) {
            return false;
        }
        this.credits--;
        return true;
    }
}
