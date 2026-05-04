package com.bibliotech.repository;

import com.bibliotech.model.Libro;
import java.util.List;
import java.util.Optional;

public interface LibroRepository {
    void guardar(Libro libro);
    Optional<Libro> buscarPorIsbn(String isbn);
    List<Libro> obtenerTodos();
}