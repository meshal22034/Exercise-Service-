package com.example.Eec_SERVIES.Modle;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;
@Data
@AllArgsConstructor
public class NewsArticle {
    @NotNull(message = "id should not be null")
    private String id;

    @NotEmpty(message = "title should not be empty")
    @Size(max = 100, message = "title should not exceed 100 characters")
    private String title;

    @NotEmpty(message = "Author should not be empty")
    @Size(min = 5, max = 20, message = "Author should be between 5 and 20")
    private String author;

    @NotEmpty(message = "Content should not be empty")
    @Size(min = 201, message = "Content should be more than 200 characters")
    private String content;

    @NotEmpty(message = "category should not be empty")
    @Pattern(regexp = "^(politics|sports|technology)$",
            message = "Category Must be either politics sports or technology only")
    private String category;

    @NotEmpty(message = "imageURL should not be empty")
    private String imageUrl;

    private boolean isPublished = false;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate publishDate;
}
