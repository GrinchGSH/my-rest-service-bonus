package com.example.myrestservice.service;

import com.example.myrestservice.model.Response;

/**
 * Сервис изменения исходящего ответа.
 */
public interface ModifyResponseService {

    Response modify(Response response);
}
