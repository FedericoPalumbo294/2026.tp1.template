package com.bibliotech.persistence;

import com.bibliotech.model.Libro;
import com.bibliotech.repository.LibroRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class LibroRepositoryMemoria implements LibroRepository {
    // Nuestra "base de datos" simulada
    private final List<Libro> libros = new ArrayList<>();

    @Override
    public void guardar(Libro libro) {
        libros.add(libro);
    }

    @Override
    public Optional<Libro> buscarPorIsbn(String isbn) {
        return libros.stream()
                .filter(l -> l.isbn().equals(isbn))
                .findFirst();
    }

    @Override
    public List<Libro> obtenerTodos() {
        return new ArrayList<>(libros);
    }
}