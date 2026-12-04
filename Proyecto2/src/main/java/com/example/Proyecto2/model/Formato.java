package com.example.Proyecto2.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name="formato")
@Getter
@Setter
@NoArgsConstructor
public class Formato {

    @Id
    private byte id;

    @Column(nullable = false, unique = true)
    private String nombre;

    @OneToMany(mappedBy = "formato")
    private List<Mazo> mazos;
}
