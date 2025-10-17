package com.tenpo.sincrono.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.tenpo.sincrono.persistence.entity.CallHistory;
import com.tenpo.sincrono.persistence.repository.CallHistoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.concurrent.CompletableFuture;

@Service
@RequiredArgsConstructor
public class HistoryService {
    private final CallHistoryRepository repository;
    private final ObjectMapper mapper;


    @Async("taskExecutor")
    public CompletableFuture<Void> recordAsync(
            LocalDateTime time,
            String endpoint,
            Object params,
            Object response,
            String error
    ) {
        return CompletableFuture.runAsync(() -> {
            CallHistory h = new CallHistory();
            h.setTimestamp(time);
            h.setEndpoint(endpoint);
            h.setParameters(toJsonSafe(params));

            if (error != null) {
                h.setError(true);
                h.setResponse(error);
            } else {
                h.setError(false);
                h.setResponse(toJsonSafe(response));
            }

            repository.save(h);
        });
    }

    private String toJsonSafe(Object value) {
        try {
            return mapper.writeValueAsString(value);
        } catch (Exception e) {
            return "{}";
        }
    }


    public Page<CallHistory> getHistory(int page, int size) {
        return repository.findAll(PageRequest.of(page, size, Sort.by("timestamp").descending()));
    }
}

