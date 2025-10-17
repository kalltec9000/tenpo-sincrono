package com.tenpo.sincrono.service;

import lombok.RequiredArgsConstructor;
import org.springframework.cache.CacheManager;
import org.springframework.cache.caffeine.CaffeineCache;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CacheService {

    private final CacheManager cacheManager;

    public Double getCachedPercentage(String cacheName, String key) {
        CaffeineCache cache = (CaffeineCache) cacheManager.getCache(cacheName);
        if (cache != null) {
            Object cached = cache.getNativeCache().getIfPresent(key);
            if (cached instanceof Double d) return d;
        }
        return null;
    }
}
