package com.byakuya.byakuapp.model;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Libro {

    @Id
    @Column(name = "id_libro", nullable = false)
    private Integer idLibro;

    @Column(length = 50, nullable = false)
    private String titulo;

    @Column(nullable = false)
    private String editorial;

}
