package uz.app.mix_tj_api.service;

import org.springframework.stereotype.Service;
import uz.app.mix_tj_api.repository.LikeRepository;

@Service
public class LikeService {
    private final LikeRepository likeRepository;
    public LikeService(LikeRepository likeRepository, LikeRepository likeRepository1) {
        this.likeRepository = likeRepository1;
    }
}
