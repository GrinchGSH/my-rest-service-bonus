package com.example.myrestservice.service;

import com.example.myrestservice.model.Request;
import com.example.myrestservice.model.Response;

/**
 * Сервис обработки входящих сообщений.
 */
public interface RequestService {

    Response process(Request request);
}
