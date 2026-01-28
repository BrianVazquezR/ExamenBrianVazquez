package com.byakuya.byakuapp.service;

import com.byakuya.byakuapp.model.Libro;

import java.util.List;

public interface LibroService {

    Libro save(Libro libro);
    Libro update(Integer id, Libro libro);
    List<Libro> findAll();
    Libro findById(Integer id);
    void delete(Integer id);
}
