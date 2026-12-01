package com.example.myrestservice.service;

import java.util.Date;

import com.example.myrestservice.model.Response;
import com.example.myrestservice.util.DateTimeUtil;

import org.springframework.stereotype.Service;

/**
 * Реализация: устанавливает системное время ответа через DateTimeUtil.
 */
@Service("systemTimeService")
public class SystemTimeModifyResponseService implements ModifyResponseService {

    @Override
    public Response modify(Response response) {
        response.setSystemTime(DateTimeUtil.getCustomFormat().format(new Date()));
        return response;
    }
}
