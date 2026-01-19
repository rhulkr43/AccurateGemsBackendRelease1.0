package com.pratham.Category.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.pratham.Category.Model.Category;
import com.pratham.Category.Service.CategoryService;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/category")
@CrossOrigin(origins = "*") // optional
public class CategoryController {
    
    @Autowired
    private CategoryService categoryService;

    // Get all categories
    @GetMapping
    public Mono<ResponseEntity<List<Category>>> getAllCategory() {
        return categoryService.getCategory()
                .collectList() // collect Flux<Category> into Mono<List<Category>>
                .map(list -> {
                    if (list.isEmpty()) {
                        return ResponseEntity.notFound().build();
                    } else {
                        return ResponseEntity.ok(list);
                    }
                });
    }


    // Get by name
    @GetMapping("/name/{name}")
    public Mono<ResponseEntity<Category>> getByName(@PathVariable("name") String name) {
        return categoryService.getCategoryByName(name)
                .map(cat -> ResponseEntity.ok(cat))
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    // Get by type
    @GetMapping("/type/{type}")
    public Flux<ResponseEntity<Category>> getByType(@PathVariable("type") String type) {
        return categoryService.getCategoryByType(type)
                .map(cat -> ResponseEntity.ok(cat))
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    // Create
    @PostMapping
    public Mono<ResponseEntity<Category>> createCategory(@RequestBody Category category) {
        return categoryService.createCategory(category)
                .map(cat -> ResponseEntity.status(HttpStatus.CREATED).body(cat))
                .onErrorResume(e -> Mono.just(ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build()));
    }

    // Update
    @PutMapping
    public Mono<ResponseEntity<Category>> updateCategory(@RequestBody Category category) {
        return categoryService.categoryById(category.getId())
                .flatMap(existing -> {
                    existing.setCatName(category.getCatName());
                    existing.setUserId(category.getUserId());
                    existing.setCatType(category.getCatType());
                    return categoryService.createCategory(existing);
                })
                .map(updated -> ResponseEntity.status(HttpStatus.CREATED).body(updated))
                .defaultIfEmpty(ResponseEntity.notFound().build())
                .onErrorResume(e -> Mono.just(ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build()));
    }

    // Delete
    @DeleteMapping("/{id}")
    public Mono<ResponseEntity<String>> deleteCategory(@PathVariable("id") Long id) {
        return categoryService.deleteCategory(id)
                .then(Mono.just(ResponseEntity.ok("Category Deleted")))
                .onErrorResume(e -> Mono.just(ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                        .body("Category Not Found")));
    }
}
