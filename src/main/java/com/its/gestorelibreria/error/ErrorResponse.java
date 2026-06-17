package com.its.gestorelibreria.error;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class ErrorResponse {
    private LocalDateTime timestamp;
    private int stato;
    private String errore;
    private String messaggio;

    public ErrorResponse(int stato, String errore, String messaggio) {
        this.timestamp = LocalDateTime.now();
        this.stato = stato;
        this.errore = errore;
        this.messaggio = messaggio;
    }
}