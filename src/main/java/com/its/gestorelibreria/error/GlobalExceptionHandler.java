package com.its.gestorelibreria.error;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // 1. 404 NOT FOUND
    @ExceptionHandler(RisorsaNonTrovataException.class)
    public ResponseEntity<ErrorResponse> gestisciRisorsaNonTrovata(RisorsaNonTrovataException ex) {
        ErrorResponse risposta = new ErrorResponse(
                HttpStatus.NOT_FOUND.value(),
                "Risorsa Non Trovata",
                ex.getMessage() // Prende il testo che hai scritto tu nel Service
        );
        return new ResponseEntity<>(risposta, HttpStatus.NOT_FOUND);
    }

    // 2. 400 BAD REQUEST
    @ExceptionHandler(ErroreValidazioneException.class)
    public ResponseEntity<ErrorResponse> gestisciErroreValidazione(ErroreValidazioneException ex) {
        ErrorResponse risposta = new ErrorResponse(
                HttpStatus.BAD_REQUEST.value(),
                "Dati non validi",
                ex.getMessage()
        );
        return new ResponseEntity<>(risposta, HttpStatus.BAD_REQUEST);
    }

    // 3. 500 INTERNAL SERVER ERROR
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> gestisciErroreGenerico(Exception ex) {
        ErrorResponse risposta = new ErrorResponse(
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                "Errore Interno del Server",
                ex.getMessage()
        );
        return new ResponseEntity<>(risposta, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}