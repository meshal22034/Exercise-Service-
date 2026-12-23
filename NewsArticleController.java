package com.example.Eec_SERVIES.Controller;

import com.example.Eec_SERVIES.Api.ApiResponse;
import com.example.Eec_SERVIES.Modle.NewsArticle;
import com.example.Eec_SERVIES.Service.NewsArticleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/news")
@RequiredArgsConstructor
public class NewsArticleController {

    private final NewsArticleService newsArticleService;

    @GetMapping("/get")
    public ResponseEntity<?> getArticles() {
        ArrayList<NewsArticle> articles = newsArticleService.getArticles();
        return ResponseEntity.status(200).body(articles);
    }

    @PostMapping("/add")
    public ResponseEntity<?> addArticles(@RequestBody @Valid NewsArticle newsArticle, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }

        newsArticleService.addArticles(newsArticle);
        return ResponseEntity.status(200).body(new ApiResponse("Article added"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateArticles(@PathVariable String id, @RequestBody @Valid NewsArticle newsArticle, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }

        boolean isUpdated = newsArticleService.updateArticles(id, newsArticle);

        if (isUpdated) {
            return ResponseEntity.status(200).body(new ApiResponse("Article updated"));
        }

        return ResponseEntity.status(404).body(new ApiResponse("Article not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteArticles(@PathVariable String id) {
        if (newsArticleService.deleteArticles(id)) {
            return ResponseEntity.status(200).body(new ApiResponse("Article deleted"));
        }

        return ResponseEntity.status(404).body(new ApiResponse("Article not found"));
    }

    @PutMapping("/publish/{id}")
    public ResponseEntity<?> publishArticles(@PathVariable String id) {
        if (newsArticleService.publishArticles(id)) {
            return ResponseEntity.status(200).body(new ApiResponse("Article published"));
        }

        return ResponseEntity.status(404).body(new ApiResponse("Article not found"));
    }

    @GetMapping("/getpublished")
    public ResponseEntity<?> getPublishedArticles() {
        ArrayList<NewsArticle> publishedArticles = newsArticleService.getPublishedArticles();

        return ResponseEntity.status(200).body(publishedArticles);
    }

    @GetMapping("/getbycategory/{category}")
    public ResponseEntity<?> getArticlesByCategory(@PathVariable String category) {
        ArrayList<NewsArticle> articlesByCategory = newsArticleService.getArticlesByCategory(category);

        if (articlesByCategory.isEmpty()) {
            return ResponseEntity.status(404).body(new ApiResponse("Articles not found"));
        }

        return ResponseEntity.status(200).body(articlesByCategory);
    }
}

