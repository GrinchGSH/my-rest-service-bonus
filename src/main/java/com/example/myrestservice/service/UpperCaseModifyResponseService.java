package com.example.myrestservice.service;

import com.example.myrestservice.model.Response;

import org.springframework.stereotype.Service;

/**
 * Реализация: приводит operationUid ответа к верхнему регистру.
 */
@Service("upperCaseService")
public class UpperCaseModifyResponseService implements ModifyResponseService {

    @Override
    public Response modify(Response response) {
        if (response.getOperationUid() != null) {
            response.setOperationUid(response.getOperationUid().toUpperCase());
        }
        return response;
    }
}
