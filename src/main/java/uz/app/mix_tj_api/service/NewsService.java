package uz.app.mix_tj_api.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import uz.app.mix_tj_api.entity.News;
import uz.app.mix_tj_api.repository.NewsRepository;

import java.util.List;

@Service
public class NewsService {
    @Autowired
    private NewsRepository newsRepository;

    public List<News> getAllNews() {
        return newsRepository.findAll();
    }

    public News createNews(News news) {
        return newsRepository.save(news);
    }

    public News getNewsById(Long id) {
        return newsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("yangilik topilmadi"));
    }

    public News updateNews(Long id, News updatedNews) {
        News news = newsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(" yangilik topilmadi"));
        news.setTitle(updatedNews.getTitle());
        news.setContent(updatedNews.getContent());
        news.setCategory(updatedNews.getCategory());
        return newsRepository.save(news);
    }

    public void deleteNews(Long id) {
        newsRepository.deleteById(id);
    }

    public List<News> searchNews(String keyword) {
        return newsRepository.searchByKeyword(keyword);
    }
}