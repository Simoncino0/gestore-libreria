package com.its.gestorelibreria.service.serviceImpl;

import com.its.gestorelibreria.dto.LibroDTO;
import com.its.gestorelibreria.entity.Libro;
import com.its.gestorelibreria.error.RisorsaNonTrovataException;
import com.its.gestorelibreria.mapper.LibroMapper;
import com.its.gestorelibreria.repository.LibroRepository;
import com.its.gestorelibreria.service.LibroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class LibroServiceImpl implements LibroService {

    @Autowired
    private LibroRepository libroRepository;

    @Override
    public List<LibroDTO> ottieniTutti() {

        List<Libro> libriEntity = libroRepository.findAll();

        List<LibroDTO> libriDTO = new ArrayList<>();

        for (Libro libro : libriEntity) {
            LibroDTO dto = LibroMapper.toDTO(libro);
            libriDTO.add(dto);
        }

        return libriDTO;
    }

    @Override
    public LibroDTO ottieniPerId(Long id) {
        Optional<Libro> risultato = libroRepository.findById(id);

        if (risultato.isPresent()) {
            Libro libro = risultato.get();
            return LibroMapper.toDTO(libro);
        } else {
            throw new RisorsaNonTrovataException("Libro con ID " + id + " non trovato.");
        }
    }

    @Override
    public LibroDTO salvaOAggiorna(LibroDTO dto) {
        if (dto.getId() != null) {
            boolean esiste = libroRepository.existsById(dto.getId());
            if (esiste == false) {
                throw new RisorsaNonTrovataException("Impossibile aggiornare: Libro con ID " + dto.getId() + " non trovato.");
            }
        }

        Libro libroDaSalvare = LibroMapper.toEntity(dto);
        Libro libroSalvato = libroRepository.save(libroDaSalvare);

        return LibroMapper.toDTO(libroSalvato);
    }

    @Override
    public String elimina(Long id) {
        if (libroRepository.existsById(id) == false) {
            throw new RisorsaNonTrovataException("Impossibile eliminare: Libro con ID " + id + " non trovato.");
        }

        libroRepository.deleteById(id);
        return "Libro eliminato con successo.";
    }

    @Override
    public LibroDTO cercaPerIsbn(String isbn) {
        Optional<Libro> risultato = libroRepository.findByIsbn(isbn);

        if (risultato.isPresent()) {
            return LibroMapper.toDTO(risultato.get());
        } else {
            throw new RisorsaNonTrovataException("Nessun libro trovato con ISBN: " + isbn);
        }
    }

    @Override
    public List<LibroDTO> cercaPerTitolo(String titolo) {
        List<Libro> libriEntity = libroRepository.findByTitoloContainingIgnoreCase(titolo);

        if (libriEntity.isEmpty()) {
            throw new RisorsaNonTrovataException("Nessun libro trovato con titolo contenente: " + titolo);
        }

        List<LibroDTO> libriDTO = new ArrayList<>();
        for (Libro libro : libriEntity) {
            libriDTO.add(LibroMapper.toDTO(libro));
        }
        return libriDTO;
    }

    @Override
    public List<LibroDTO> cercaPerAutore(String autore) {
        List<Libro> libriEntity = libroRepository.findByAutoreContainingIgnoreCase(autore);

        if (libriEntity.isEmpty()) {
            throw new RisorsaNonTrovataException("Nessun libro trovato per l'autore: " + autore);
        }

        List<LibroDTO> libriDTO = new ArrayList<>();
        for (Libro libro : libriEntity) {
            libriDTO.add(LibroMapper.toDTO(libro));
        }
        return libriDTO;
    }
}