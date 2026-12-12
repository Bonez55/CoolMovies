package xxx.coolmovies.backend.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "comments")
public class Comment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 1000)
    private String text;

    @CreationTimestamp
    private LocalDateTime createdAt;

    // Ryšys su vartotoju (kas parašė)
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    // Ryšys su filmu (prie kurio parašė)
    @ManyToOne
    @JoinColumn(name = "movie_id", nullable = false)
    private Movie movie;

    // Comment.java fragmentas
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CommentStatus status = CommentStatus.PENDING; // Numatytasis
}