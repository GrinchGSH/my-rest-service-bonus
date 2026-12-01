package com.example.myrestservice.service;

import com.example.myrestservice.model.ErrorCodes;
import com.example.myrestservice.model.ErrorMessages;
import com.example.myrestservice.model.Request;
import com.example.myrestservice.model.Response;
import com.example.myrestservice.exception.UnsupportedCodeException;

import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Service;

/**
 * Реализация сервиса обработки входящих сообщений.
 */
@Slf4j
@Service
public class RequestServiceImpl implements RequestService {

    @Override
    public Response process(Request request) {
        log.info("Обработка запроса с uid = {}", request.getUid());

        if ("123".equals(request.getUid())) {
            throw new UnsupportedCodeException("Неподдерживаемый код uid = " + request.getUid());
        }

        return Response.builder()
                .uid(request.getUid())
                .operationUid(request.getOperationUid())
                .code("success")
                .errorCode(ErrorCodes.NONE)
                .errorMessage(ErrorMessages.NONE)
                .build();
    }
}
