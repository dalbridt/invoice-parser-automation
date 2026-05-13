package org;

import java.io.File;
import java.net.URI;
import java.net.http.HttpRequest;

public class LlmRequestService {

    public static void buildRequest (File file) {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(ConfigLoader.getProperty("ai.host")))
                .header("Authorization", ConfigLoader.getProperty("ai.token"))
                .header("Content-Type", "")
                .POST(HttpRequest.BodyPublishers.ofString(""))
                .build();
    }
}
