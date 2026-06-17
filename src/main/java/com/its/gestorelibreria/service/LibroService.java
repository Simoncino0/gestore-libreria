package com.its.gestorelibreria.service;

import com.its.gestorelibreria.dto.LibroDTO;

import java.util.List;

public interface LibroService {
    List<LibroDTO> ottieniTutti();
    LibroDTO ottieniPerId(Long id);
    LibroDTO salvaOAggiorna(LibroDTO dto);
    String elimina(Long id);

    // Metodi di ricerca specifici
    LibroDTO cercaPerIsbn(String isbn);
    List<LibroDTO> cercaPerTitolo(String titolo);
    List<LibroDTO> cercaPerAutore(String autore);
}