package uz.app.mix_tj_api.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Like {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "news_id", nullable = true)
    private News news;

    @ManyToOne
    @JoinColumn(name = "video_id", nullable = true)
    private Video video;

    @ManyToOne
    @JoinColumn(name = "comment_id", nullable = true)
    private Comment comment;

    private boolean isLike;
}