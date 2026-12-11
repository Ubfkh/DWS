package com.example.Proyecto2.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name="carta")
@Getter
@Setter
@NoArgsConstructor
public class Carta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String mana_cost;

    @Column(nullable = false)
    private String type_line;

    @Column
    private String oracle_text;

    @Column
    private String power;

    @Column
    private String toughness;

    @ManyToOne(optional = false)
    @JoinColumn(name = "identidadColor_id", nullable = false)
    private IdentidadColor identidadColor;

    @ManyToMany(mappedBy = "cartas")
    private Set<Mazo> mazos = new HashSet<>();
}
