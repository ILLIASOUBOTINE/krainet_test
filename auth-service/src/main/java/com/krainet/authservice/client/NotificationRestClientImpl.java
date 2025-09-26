package com.krainet.authservice.client;

import com.krainet.authservice.dto.UserEventDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.client.RestClient;

@RequiredArgsConstructor
public class NotificationRestClientImpl implements NotificationRestClient {

    private final RestClient restClient;

    @Override
    public void sendEmailUserEventToAdmins(UserEventDto userEventDto) {
        try {
            this.restClient
                    .post()
                    .uri("/user-event")
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(userEventDto)
                    .retrieve()
                    .toBodilessEntity();
        } catch (Exception e) {
            System.err.printf("Не удалось отправить уведомление на Notification Service: %s%n", e.getMessage());
        }


    }
}
