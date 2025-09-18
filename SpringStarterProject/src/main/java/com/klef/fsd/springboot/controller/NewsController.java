package com.klef.fsd.springboot.controller;

import com.klef.fsd.springboot.model.NewsArticle;
import com.klef.fsd.springboot.service.NewsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/news")
//@CrossOrigin("http://localhost:5173/")
@CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")



public class NewsController {

    @Autowired
    private NewsService newsService;

    @GetMapping
    public List<NewsArticle> getAllNews() {
        return newsService.getAllNews();
    }

    @GetMapping("/{source}")
    public List<NewsArticle> getNewsBySource(@PathVariable String source) {
        return newsService.getNewsBySource(source);
    }

    @PostMapping
    public NewsArticle addNews(@RequestBody NewsArticle newsArticle) {
        return newsService.saveNews(newsArticle);
    }
}
