package com.krainet.authservice.config;

import com.krainet.authservice.client.NotificationRestClient;
import com.krainet.authservice.client.NotificationRestClientImpl;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.support.BasicAuthenticationInterceptor;
import org.springframework.web.client.RestClient;

@Configuration
public class ClientBeans {

    @Bean
    public NotificationRestClient notificationRestClient(
            @Value("${service.notification.uri}") String notificationBaseUri,
            @Value("${service.notification.username}") String notificationUsername,
            @Value("${service.notification.password}") String notificationPassword
    ) {
        return new NotificationRestClientImpl(RestClient.builder()
                .baseUrl(notificationBaseUri)
                .requestInterceptor(new BasicAuthenticationInterceptor(notificationUsername, notificationPassword))
                .build());
    }
}
