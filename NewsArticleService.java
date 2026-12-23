package com.example.Eec_SERVIES.Service;

import com.example.Eec_SERVIES.Modle.NewsArticle;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class NewsArticleService {
    ArrayList<NewsArticle> articles= new ArrayList<>();

    public ArrayList<NewsArticle> getArticles() {
        return articles;
    }public void addArticles(NewsArticle newsArticle){
        articles.add(newsArticle);
    }
    public boolean updateArticles(String id, NewsArticle newsArticle) {
        for (int i = 0; i < articles.size(); i++) {
            if (articles.get(i).getId().equalsIgnoreCase(id)) {
                articles.set(i, newsArticle);
                return true;
            }
        }
        return false;
    }
    public boolean deleteArticles(String id) {
        for (NewsArticle newsArticle : articles) {
            if (newsArticle.getId().equalsIgnoreCase(id)) {
                articles.remove(newsArticle);
                return true;
            }
        }
        return false;
    }
    public boolean publishArticles(String id) {
        for (NewsArticle newsArticle : articles) {
            if (newsArticle.getId().equalsIgnoreCase(id)) {
                newsArticle.setPublished(true);
                return true;
            }
        }
        return false;
    }
    public ArrayList<NewsArticle> getPublishedArticles() {
        ArrayList<NewsArticle> publishedArticles = new ArrayList<>();

        for (NewsArticle newsArticle : articles) {
            if (newsArticle.isPublished()) {
                publishedArticles.add(newsArticle);
            }
        }
        return publishedArticles;
    }
    public ArrayList<NewsArticle> getArticlesByCategory(String category) {
        ArrayList<NewsArticle> articlesByCategory = new ArrayList<>();

        for (NewsArticle newsArticle : articles) {
            if (newsArticle.getCategory().equalsIgnoreCase(category)) {
                articlesByCategory.add(newsArticle);
            }
        }
        return articlesByCategory;
    }


}

