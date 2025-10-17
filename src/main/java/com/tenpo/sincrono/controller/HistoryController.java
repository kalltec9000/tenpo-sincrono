package com.tenpo.sincrono.controller;

import com.tenpo.sincrono.persistence.entity.CallHistory;
import com.tenpo.sincrono.persistence.repository.CallHistoryRepository;
import com.tenpo.sincrono.service.HistoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/history")
@RequiredArgsConstructor
public class HistoryController {

    private final HistoryService historyService;

    @GetMapping
    public Page<CallHistory> list(@RequestParam(defaultValue = "0") int page,
                                  @RequestParam(defaultValue = "20") int size) {
        return historyService.getHistory(page, size);
    }
}


