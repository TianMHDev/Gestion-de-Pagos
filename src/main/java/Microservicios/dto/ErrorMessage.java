package Microservicios.dto;

import java.time.LocalDateTime;

public class ErrorMessage {
    public String code;
    public String message;
    public String timestamp;

    public ErrorMessage(String code, String message) {
        this.code = code;
        this.message = message;
        this.timestamp = LocalDateTime.now().toString();
    }
}