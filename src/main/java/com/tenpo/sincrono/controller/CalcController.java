package com.tenpo.sincrono.controller;

import com.tenpo.sincrono.dto.CalcRequest;
import com.tenpo.sincrono.dto.CalcResponse;
import com.tenpo.sincrono.service.CalculationService;
import com.tenpo.sincrono.service.HistoryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api")
public class CalcController {
    private final CalculationService calcService;
    private final HistoryService historyService;

    public CalcController(CalculationService calcService, HistoryService historyService) {
        this.calcService = calcService;
        this.historyService = historyService;
    }

    @PostMapping("/calc")
    public ResponseEntity<CalcResponse> calc(@RequestBody CalcRequest req) {
        LocalDateTime now = LocalDateTime.now();
        try {
            CalcResponse resp = calcService.calculate(req.num1(), req.num2());
            historyService.recordAsync(now, "/api/calc", req, resp, null);
            return ResponseEntity.ok(resp);
        } catch (Exception ex) {
            historyService.recordAsync(now, "/api/calc", req, null, ex.getMessage());
            throw ex;
        }
    }
}
