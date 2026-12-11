package com.example.Proyecto2.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name="identidadColor")
@Getter
@Setter
@NoArgsConstructor
public class IdentidadColor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private byte id;

    @Column(nullable = false, unique = true)
    private String nombre;

    @Column(nullable = false)
    private String colores;

    @OneToMany(mappedBy = "identidadColor")
    private List<Carta> cartas;

    @OneToMany(mappedBy = "identidadColor")
    private List<Mazo> mazos;
}
