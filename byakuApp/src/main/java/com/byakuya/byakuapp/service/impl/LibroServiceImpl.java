package com.byakuya.byakuapp.service.impl;

import com.byakuya.byakuapp.model.Libro;
import com.byakuya.byakuapp.repository.LibroRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.byakuya.byakuapp.service.LibroService;

import java.util.List;

@Service
@RequiredArgsConstructor
class LibroServiceImpl implements LibroService {

    private final LibroRepo repo;

    @Override
    public Libro save(Libro libro) {
        return repo.save(libro);
    }

    @Override
    public Libro update(Integer id, Libro libro) {
        libro.setIdLibro(id);
        return repo.save(libro);
    }

    @Override
    public List<Libro> findAll() {
        return repo.findAll();
    }

    @Override
    public Libro findById(Integer id) {
        return repo.findById(id).orElse(new Libro(999,"DEFAULT","GATITO"));
    }

    @Override
    public void delete(Integer id) {
        repo.deleteById(id);
    }
}
