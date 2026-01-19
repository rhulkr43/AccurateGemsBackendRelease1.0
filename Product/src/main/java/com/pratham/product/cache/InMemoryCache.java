package com.pratham.product.cache;

import java.util.Collection;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class InMemoryCache<K, V> {

    private final ConcurrentHashMap<K, CacheObject<V>> cache = new ConcurrentHashMap<>();

    public void put(K key, V value, long ttlMillis) {
        long expiryTime = System.currentTimeMillis() + ttlMillis;
        cache.put(key, new CacheObject<>(value, expiryTime));
    }

    public V get(K key) {
        CacheObject<V> obj = cache.get(key);
        if (obj == null) return null;

        if (System.currentTimeMillis() > obj.expiryTime) {
            cache.remove(key);
            return null;
        }
        return obj.value;
    }

    public void cleanup() {
        long now = System.currentTimeMillis();
        cache.forEach((key, obj) -> {
            if (now > obj.expiryTime) {
                cache.remove(key);
                System.out.println("Removed expired cache key: " + key);
            }
        });
    }

    private static class CacheObject<V> {
        V value;
        long expiryTime;

        CacheObject(V value, long expiryTime) {
            this.value = value;
            this.expiryTime = expiryTime;
        }
    }

    /** ✅ Get only values (ignoring expired entries) */
    public Collection<V> getAllValues() {
        long now = System.currentTimeMillis();
        return cache.values().stream()
                .filter(obj -> now <= obj.expiryTime)
                .map(obj -> obj.value)
                .collect(Collectors.toList());
    }

    /** ✅ Get all keys (ignoring expired ones) */
    public Set<K> getAllKeys() {
        long now = System.currentTimeMillis();
        return cache.entrySet().stream()
                .filter(e -> now <= e.getValue().expiryTime)
                .map(e -> e.getKey())
                .collect(Collectors.toSet());
    }
}
