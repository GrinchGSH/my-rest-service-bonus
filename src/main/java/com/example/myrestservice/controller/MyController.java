package com.example.myrestservice.controller;

import com.example.myrestservice.model.Request;
import com.example.myrestservice.model.Response;
import com.example.myrestservice.service.AnnualBonusService;
import com.example.myrestservice.service.ModifyResponseService;
import com.example.myrestservice.service.RequestService;

import jakarta.validation.Valid;

import lombok.extern.slf4j.Slf4j;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Контроллер REST-сервиса.
 */
@Slf4j
@RestController
@RequestMapping("/api/v1")
public class MyController {

    private final RequestService requestService;
    private final AnnualBonusService annualBonusService;
    private final ModifyResponseService modifyResponseService;

    public MyController(RequestService requestService,
                        AnnualBonusService annualBonusService,
                        @Qualifier("systemTimeService") ModifyResponseService modifyResponseService) {
        this.requestService = requestService;
        this.annualBonusService = annualBonusService;
        this.modifyResponseService = modifyResponseService;
    }

    @PostMapping("/message")
    public Response handle(@Valid @RequestBody Request request) {
        log.info("Получен request: {}", request);

        Response response = requestService.process(request);
        response = modifyResponseService.modify(response);

        if (request.getPosition() != null) {
            response.setAnnualBonus(annualBonusService.calculate(request));
            if (request.getPosition().isManager()) {
                response.setQuarterlyBonus(annualBonusService.calculateQuarterlyBonus(request));
            }
        }

        log.info("Сформирован response: {}", response);
        return response;
    }
}
