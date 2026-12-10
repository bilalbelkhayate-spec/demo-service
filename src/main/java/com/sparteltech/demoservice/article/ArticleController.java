package com.sparteltech.demoservice.article;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/articles")
public class ArticleController {

    @GetMapping
    public List<Article> lister() {
        return List.of(
            new Article(1L, "Clavier", 49.90),
            new Article(2L, "Souris", 19.90),
            new Article(3L, "Écran", 189.00)
        );
    }
}