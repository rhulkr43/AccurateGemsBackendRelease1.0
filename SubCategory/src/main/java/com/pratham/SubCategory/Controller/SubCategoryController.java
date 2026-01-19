package com.pratham.SubCategory.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.pratham.SubCategory.Model.SubCategory;
import com.pratham.SubCategory.Service.SubCategoryService;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@CrossOrigin(origins = "*") // optional
@RequestMapping("/api/subcategory")
public class SubCategoryController {

    @Autowired
    private SubCategoryService subCategoryService;

    // Get all subcategories
    @GetMapping
    public Mono<ResponseEntity<Flux<SubCategory>>> getAllSubCategory() {
        Flux<SubCategory> subCategories = subCategoryService.getAllCategory();
        return Mono.just(subCategories)
                .map(list -> ResponseEntity.ok(list))
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    // Create SubCategory
    @PostMapping
    public Mono<ResponseEntity<SubCategory>> create(@RequestBody SubCategory subCategory) {
        return subCategoryService.createSubCategory(subCategory)
                .map(cat -> ResponseEntity.status(HttpStatus.CREATED).body(cat))
                .onErrorResume(e -> Mono.just(ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build()));
    }

    // Update SubCategory
    @PutMapping
    public Mono<ResponseEntity<SubCategory>> update(@RequestBody SubCategory subCategory) {
        return subCategoryService.updateSubCategory(subCategory)
                .map(cat -> ResponseEntity.ok(cat))
                .defaultIfEmpty(ResponseEntity.notFound().build())
                .onErrorResume(e -> Mono.just(ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build()));
    }

    // Get by Category ID
    @GetMapping("getByCatId/{id}")
    public Mono<ResponseEntity<Flux<SubCategory>>> getByCategoryId(@PathVariable("id") Long id) {
        Flux<SubCategory> subCategories = subCategoryService.getByCategoryId(id);
        return Mono.just(subCategories)
                .map(list -> ResponseEntity.ok(list))
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    // Get by Category Name
    @GetMapping("getByCatIdName/{catName}")
    public Mono<ResponseEntity<Flux<SubCategory>>> getByCategoryName(@PathVariable("catName") String catName) {
        Flux<SubCategory> subCategories = subCategoryService.getByCategoryIdName(catName);
        return Mono.just(subCategories)
                .map(list -> ResponseEntity.ok(list))
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    // Get by SubCategory ID
    @GetMapping("id/{id}")
    public Mono<ResponseEntity<SubCategory>> getById(@PathVariable("id") Long id) {
        return subCategoryService.getCategory(id)
                .map(cat -> ResponseEntity.ok(cat))
                .defaultIfEmpty(ResponseEntity.notFound().build())
                .onErrorResume(e -> Mono.just(ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build()));
    }
}
