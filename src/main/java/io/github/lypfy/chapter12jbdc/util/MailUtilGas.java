package io.github.lypfy.chapter12jbdc.util;

import com.google.gson.Gson;
import jakarta.mail.MessagingException;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.HashMap;
import java.util.Map;

public class MailUtilGas {

    private static final HttpClient HTTP_CLIENT = HttpClient.newBuilder()
            .followRedirects(HttpClient.Redirect.NORMAL)
            .build();
    private static final Gson GSON = new Gson();

    public static void sendMail(String to, String from,
            String subject, String body, boolean bodyIsHTML)
            throws MessagingException {

        String gasUrl = System.getenv("GAS_MAIL_URL");
        if (gasUrl == null || gasUrl.isBlank()) {
            throw new MessagingException("Thiếu biến môi trường GAS_MAIL_URL");
        }

        Map<String, Object> payload = new HashMap<>();
        payload.put("to", to);
        payload.put("subject", subject);
        payload.put("body", body);
        payload.put("isHTML", bodyIsHTML);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(gasUrl.trim()))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(GSON.toJson(payload)))
                .build();

        try {
            HttpResponse<String> response = HTTP_CLIENT.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() < 200 || response.statusCode() >= 300 || response.body().contains("\"error\"")) {
                throw new MessagingException("Google Apps Script error (" + response.statusCode() + "): " + response.body());
            }
        } catch (IOException e) {
            throw new MessagingException("Lỗi kết nối Google Apps Script: " + e.getMessage(), e);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new MessagingException("Gửi email bị gián đoạn", e);
        }
    }
}