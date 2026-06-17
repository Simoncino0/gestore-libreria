package com.its.gestorelibreria.mapper;

import com.its.gestorelibreria.dto.LibroDTO;
import com.its.gestorelibreria.entity.Libro;

public class LibroMapper {

    public static LibroDTO toDTO(Libro entity) {
        if (entity == null) {
            return null;
        }

        LibroDTO dto = new LibroDTO();
        dto.setId(entity.getId());
        dto.setTitolo(entity.getTitolo());
        dto.setAutore(entity.getAutore());
        dto.setIsbn(entity.getIsbn());
        dto.setCategoria(entity.getCategoria());
        dto.setAnnoPubblicazione(entity.getAnnoPubblicazione());
        dto.setPrezzo(entity.getPrezzo());

        return dto;
    }

    public static Libro toEntity(LibroDTO dto) {
        if (dto == null) {
            return null;
        }

        Libro entity = new Libro();
        entity.setId(dto.getId());
        entity.setTitolo(dto.getTitolo());
        entity.setAutore(dto.getAutore());
        entity.setIsbn(dto.getIsbn());
        entity.setCategoria(dto.getCategoria());
        entity.setAnnoPubblicazione(dto.getAnnoPubblicazione());
        entity.setPrezzo(dto.getPrezzo());

        return entity;
    }
}