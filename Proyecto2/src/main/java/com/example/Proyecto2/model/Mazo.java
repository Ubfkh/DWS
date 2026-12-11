package com.example.Proyecto2.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name="mazo")
@Getter
@Setter
@NoArgsConstructor
public class Mazo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false)
    private String nombre;

    @ManyToOne(optional = false)
    @JoinColumn(name = "identidadColor_id", nullable = false)
    private IdentidadColor identidadColor;

    @ManyToMany
    @JoinTable(
            name = "mazo-carta",
            joinColumns = @JoinColumn(name = "mazo_id"),
            inverseJoinColumns = @JoinColumn(name = "carta_id")
    )
    private Set<Carta> cartas = new HashSet<>();
}
