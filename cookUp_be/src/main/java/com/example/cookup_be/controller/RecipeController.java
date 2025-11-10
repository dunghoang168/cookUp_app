package com.example.cookup_be.controller;

import com.example.cookup_be.model.Recipe;
import com.example.cookup_be.service.FileUploadService;
import com.example.cookup_be.service.RecipeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/recipes")
@CrossOrigin(origins = "*")
public class RecipeController {

    @Autowired
    private RecipeService recipeService;

    @Autowired
    private FileUploadService fileUploadService;

    @PostMapping("/add")
    public ResponseEntity<?> addRecipe(
            @RequestParam("title") String title,
            @RequestParam("description") String description,
            @RequestParam(value = "authorName", required = false) String authorName,
            @RequestParam(value = "image", required = false) MultipartFile image,
            @RequestParam(value = "video", required = false) MultipartFile video
    ) {
        try {
            Recipe recipe = new Recipe();
            recipe.setTitle(title);
            recipe.setDescription(description);
            recipe.setAuthorName(authorName);

            if (image != null && !image.isEmpty()) {
                String imageUrl = fileUploadService.uploadFile(image, "cookup/images");
                recipe.setImageUrl(imageUrl);
            }

            if (video != null && !video.isEmpty()) {
                String videoUrl = fileUploadService.uploadFile(video, "cookup/videos");
                recipe.setVideoUrl(videoUrl);
            }

            Recipe saved = recipeService.saveRecipe(recipe);
            return ResponseEntity.ok(saved);

        } catch (Exception e) {
            return ResponseEntity.status(500).body("Lỗi khi lưu công thức: " + e.getMessage());
        }
    }

    @GetMapping
    public ResponseEntity<?> getAllRecipes() {
        return ResponseEntity.ok(recipeService.getAllRecipes());
    }
}
