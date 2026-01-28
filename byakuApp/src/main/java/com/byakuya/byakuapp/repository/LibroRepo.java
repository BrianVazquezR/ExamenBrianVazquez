package com.byakuya.byakuapp.repository;

import com.byakuya.byakuapp.model.Libro;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LibroRepo extends JpaRepository<Libro, Integer> {
}
