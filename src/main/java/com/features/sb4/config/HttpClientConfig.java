package com.features.sb4.config;

import com.features.sb4.service.CustomApiClient;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.service.registry.ImportHttpServices;

@Configuration
@ImportHttpServices({CustomApiClient.class})
public class HttpClientConfig {
}
