package uz.app.mix_tj_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.app.mix_tj_api.entity.Video;

public interface VideoRepository extends JpaRepository<Video, Long> {
    public Video findByVideoId(Long videoId);

    public Video findByVideoTitle(String videoTitle);
}
