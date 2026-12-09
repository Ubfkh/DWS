package com.example.Proyecto2.repository;

import com.example.Proyecto2.model.Carta;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartaRepository extends JpaRepository<Carta, Long> {
}
