package uz.app.mix_tj_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.app.mix_tj_api.entity.Like;

import java.util.List;
import java.util.Optional;

public interface LikeRepository extends JpaRepository<Like, Long> {
    Optional<Like> findByUserIdAndNewsId(Long userId, Long newsId);
    Optional<Like> findByUserIdAndVideoId(Long userId, Long videoId);
    Optional<Like> findByUserIdAndCommentId(Long userId, Long commentId);
    List<Like> findByNewsId(Long newsId);
    List<Like> findByVideoId(Long videoId);
    List<Like> findByCommentId(Long commentId);
}
