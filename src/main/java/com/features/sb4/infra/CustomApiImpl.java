package com.features.sb4.infra;

import com.features.sb4.exceptions.CustomClientApiException;
import com.features.sb4.service.CustomApiClient;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.Nullable;
import org.springframework.resilience.annotation.Retryable;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class CustomApiImpl implements CustomApiInterface {

    private CustomApiClient customApiClient;

    public CustomApiImpl(CustomApiClient customApiClient) {
        this.customApiClient = customApiClient;
    }

    @Override
    @Retryable(maxRetries = 3, delay = 1000, multiplier = 2, includes = Exception.class)
    public String getObjects() throws CustomClientApiException {
        try {

            return customApiClient.getObjects();
        } catch (Exception e) {
            log.warn("===========Trying getObjects============");
            throw new CustomClientApiException("=============== Service is not reachable ==================");
        }
    }

    @Override
    public  String getObjectById(String id) throws CustomClientApiException {
        try {
            return customApiClient.getObjectById(id);
        } catch (Exception e) {
            throw new CustomClientApiException("=============Trying getObjectById============");
        }
    }

    @Override
    public @Nullable String getMetaTag(String tag) {
        return null;
    }
}
