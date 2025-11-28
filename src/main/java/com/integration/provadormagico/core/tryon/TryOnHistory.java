package com.integration.provadormagico.core.tryon;

import com.integration.provadormagico.core.user.UserEntity;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "try_on_history")
public class TryOnHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private UserEntity user;

    @Column(nullable = false)
    private String resultImageUrl;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    public TryOnHistory() {}

    public TryOnHistory(UserEntity user, String resultImageUrl) {
        this.user = user;
        this.resultImageUrl = resultImageUrl;
    }

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public UserEntity getUser() { return user; }
    public String getResultImageUrl() { return resultImageUrl; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
