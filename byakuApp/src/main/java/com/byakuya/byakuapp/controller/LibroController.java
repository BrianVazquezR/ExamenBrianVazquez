package com.byakuya.byakuapp.controller;

import com.byakuya.byakuapp.model.Libro;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.byakuya.byakuapp.service.LibroService;

import java.util.List;


@RestController
@RequestMapping("/v1/libros")
@RequiredArgsConstructor
public class LibroController {

    private final LibroService service;

    @GetMapping
    public ResponseEntity<List<Libro>> getAllLibros(){
        List<Libro> list = service.findAll();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Libro> getLibro(@PathVariable("id") Integer id){
        Libro Libro = service.findById(id);
        return ResponseEntity.ok(Libro);
    }

    @PostMapping
    public ResponseEntity<Libro> saveLibro(@RequestBody Libro libro){
        Libro newLibro = service.save(libro);
        return  ResponseEntity.status(HttpStatus.CREATED).body(newLibro);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLibro(@PathVariable("id") Integer id){
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

}
