package uz.app.mix_tj_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.app.mix_tj_api.entity.Comment;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {
    public List<Comment> findByNewsId(Long newsId);
}
