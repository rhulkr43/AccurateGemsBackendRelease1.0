package com.pratham.SubCategory.Service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.pratham.SubCategory.Model.SubCategory;
import com.pratham.SubCategory.Repository.SubsubCategoryRepository;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

@Service
public class SubCategoryService {

    @Autowired
    private WebClient webClient;

    @Autowired
    private SubsubCategoryRepository subCategoryRepository;

    // Create SubCategory
    public Mono<SubCategory> createSubCategory(SubCategory subcategory) {
        return Mono.fromCallable(() -> subCategoryRepository.save(subcategory))
                   .subscribeOn(Schedulers.boundedElastic());
    }

    // Update SubCategory
    public Mono<SubCategory> updateSubCategory(SubCategory sub) {
        return Mono.fromCallable(() -> subCategoryRepository.findById(sub.getId()))
                   .flatMap(optional -> optional.map(existing -> {
                       existing.setCatName(sub.getCatName());
                       existing.setName(sub.getName());
                       existing.setIsActive(sub.getIsActive());
                       subCategoryRepository.save(existing);
                       return existing;
                   }).map(Mono::just).orElseGet(Mono::empty))
                   .subscribeOn(Schedulers.boundedElastic());
    }

    // Get all SubCategories
    public Flux<SubCategory> getAllCategory() {
        return Mono.fromCallable(() -> subCategoryRepository.findAll())
                   .flatMapMany(Flux::fromIterable)
                   .subscribeOn(Schedulers.boundedElastic());
    }

    // Get SubCategory by ID
    public Mono<SubCategory> getCategory(Long id) {
        return Mono.fromCallable(() -> subCategoryRepository.findById(id))
                   .flatMap(optional -> optional.map(Mono::just).orElseGet(Mono::empty))
                   .subscribeOn(Schedulers.boundedElastic());
    }

    // Get SubCategories by Category ID
    public Flux<SubCategory> getByCategoryId(Long id) {
        return Mono.fromCallable(() -> subCategoryRepository.findByCatId(id))
                   .flatMapMany(Flux::fromIterable)
                   .subscribeOn(Schedulers.boundedElastic());
    }

    // Get SubCategories by Category Name
    public Flux<SubCategory> getByCategoryIdName(String catName) {
        return Mono.fromCallable(() -> subCategoryRepository.getByCategoryIdName(catName))
                   .flatMapMany(Flux::fromIterable)
                   .subscribeOn(Schedulers.boundedElastic());
    }
}
