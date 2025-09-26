package com.krainet.authservice.client;

import com.krainet.authservice.dto.UserEventDto;

public interface NotificationRestClient {
    void sendEmailUserEventToAdmins(UserEventDto userEventDto);
}
