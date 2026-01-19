package com.pratham.Category.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.pratham.Category.Model.Category;
import com.pratham.Category.Repository.CategoryRepository;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

@Service
public class CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    // Cache all categories
    @Cacheable(value = "categories")
    public Flux<Category> getCategory() {
        return Mono.fromCallable(() -> categoryRepository.findAll())
                   .flatMapMany(Flux::fromIterable)
                   .subscribeOn(Schedulers.boundedElastic());
    }

    // Cache by name
    @Cacheable(value = "categoryByName", key = "#name")
    public Mono<Category> getCategoryByName(String name) {
        return Mono.fromCallable(() -> categoryRepository.getCategoryByName(name))
                   .subscribeOn(Schedulers.boundedElastic());
    }

    // Create or update category → evict caches
    @CacheEvict(value = {"categories", "categoryByName"}, allEntries = true)
    public Mono<Category> createCategory(Category category) {
        return Mono.fromCallable(() -> categoryRepository.save(category))
                   .subscribeOn(Schedulers.boundedElastic());
    }

    // Find by ID
    public Mono<Category> categoryById(Long id) {
        return Mono.fromCallable(() -> categoryRepository.findById(id))
                   .flatMap(opt -> opt.map(Mono::just).orElseGet(Mono::empty))
                   .subscribeOn(Schedulers.boundedElastic());
    }

    // Delete category → evict caches
    @CacheEvict(value = {"categories", "categoryByName"}, allEntries = true)
    public Mono<Void> deleteCategory(Long id) {
        return Mono.fromRunnable(() -> {
            Optional<Category> cat = categoryRepository.findById(id);
            cat.ifPresent(c -> categoryRepository.deleteById(id));
        }).subscribeOn(Schedulers.boundedElastic()).then();
    }

    // Get categories by type
    @Cacheable(value = "categoryByType", key = "#type")
    public Flux<Category> getCategoryByType(String type) {
        return Mono.fromCallable(() -> categoryRepository.getCategoryByType(type))
                   .flatMapMany(Flux::fromIterable)
                   .subscribeOn(Schedulers.boundedElastic());
    }
}
