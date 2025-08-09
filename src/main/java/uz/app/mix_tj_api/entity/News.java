package uz.app.mix_tj_api.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;


    @Entity
    @Data
    public class News {
        @Id
        @GeneratedValue(strategy = GenerationType.SEQUENCE)
        private Long id;
        private String title;
        private String content;
        private String category;




        @ManyToOne
        @JoinColumn(name = "user_id")
        private User author;
    }


