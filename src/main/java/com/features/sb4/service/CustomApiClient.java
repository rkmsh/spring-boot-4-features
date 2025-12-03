package com.features.sb4.service;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;

@HttpExchange(value = "https://api.restful-api.dev")
public interface CustomApiClient {

    @GetExchange(value = "/objectss")
    public String getObjects();

    @GetExchange(value = "/objects/{id}")
    public String getObjectById(@PathVariable String id);
}
