package com.its.gestorelibreria.controller;

import com.its.gestorelibreria.dto.LibroDTO;

import com.its.gestorelibreria.service.LibroService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/libri")
@Tag(name = "Libreria", description = "API per la gestione dei libri")
public class LibroController {

    @Autowired
    private LibroService libroService;

    @GetMapping
    @Operation(summary = "Ottieni tutti i libri")
    public ResponseEntity<List<LibroDTO>> getAll() {
        return ResponseEntity.ok(libroService.ottieniTutti());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Ottieni libro per ID")
    public ResponseEntity<LibroDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(libroService.ottieniPerId(id));
    }

    @PostMapping("/salva")
    @Operation(summary = "Salva o Aggiorna un libro", description = "Inserire ID nel JSON per aggiornare, omettere per creare")
    public ResponseEntity<LibroDTO> saveOrUpdate(@RequestBody LibroDTO dto) {
        return ResponseEntity.ok(libroService.salvaOAggiorna(dto));
    }

    @DeleteMapping("/elimina/{id}")
    @Operation(summary = "Elimina un libro tramite ID")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        return ResponseEntity.ok(libroService.elimina(id));
    }

    // --- ENDPOINT DI RICERCA PERSONALIZZATI ---

    @GetMapping("/cerca/isbn/{isbn}")
    @Operation(summary = "Cerca un libro per ISBN esatto")
    public ResponseEntity<LibroDTO> searchByIsbn(@PathVariable String isbn) {
        return ResponseEntity.ok(libroService.cercaPerIsbn(isbn));
    }

    @GetMapping("/cerca/titolo")
    @Operation(summary = "Cerca libri per Titolo (parziale)")
    public ResponseEntity<List<LibroDTO>> searchByTitolo(@RequestParam String titolo) {
        return ResponseEntity.ok(libroService.cercaPerTitolo(titolo));
    }

    @GetMapping("/cerca/autore")
    @Operation(summary = "Cerca libri per Autore (parziale)")
    public ResponseEntity<List<LibroDTO>> searchByAutore(@RequestParam String autore) {
        return ResponseEntity.ok(libroService.cercaPerAutore(autore));
    }
}