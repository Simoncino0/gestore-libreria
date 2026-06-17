package com.its.gestorelibreria.error;

public class ErroreValidazioneException extends RuntimeException {

    public ErroreValidazioneException(String messaggio) {
        super(messaggio);
    }
}