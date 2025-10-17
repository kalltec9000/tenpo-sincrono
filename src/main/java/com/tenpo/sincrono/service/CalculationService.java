package com.tenpo.sincrono.service;

import com.tenpo.sincrono.dto.CalcResponse;
import com.tenpo.sincrono.proxy.PercentageServiceClient;
import jakarta.persistence.Cache;
import jakarta.persistence.Cacheable;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.caffeine.CaffeineCache;
import org.springframework.cache.caffeine.CaffeineCacheManager;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
@RequiredArgsConstructor
public class CalculationService {

    private final PercentageServiceClient client;
    private final CacheService cacheService;


    public Double getPercentageFromExternal(double num1, double num2) {
        return client.fetchPercentage(num1,num2);
    }

    public CalcResponse calculate(double num1, double num2) {
        double sum = num1 + num2;
        Double percent;
        String source = "external";

        try {
            percent = getPercentageFromExternal(num1,num2);
        } catch (Exception ex) {
            percent = cacheService.getCachedPercentage("percentage", String.format("%d_%d",num1,num2));
            source = "cache";
        }

        double result = sum + (sum * percent / 100.0);
        return new CalcResponse(result, percent, source);
    }
}

