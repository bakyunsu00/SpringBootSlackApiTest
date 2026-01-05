package com.automatic.slack.service;

import org.springframework.web.reactive.function.client.WebClient;

public interface SlackApiService {


    void sendMessage(String message);
}
