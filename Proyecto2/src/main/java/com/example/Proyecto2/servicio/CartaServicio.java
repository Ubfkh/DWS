package com.example.Proyecto2.servicio;

import com.example.Proyecto2.repository.CartaRepository;
import org.springframework.stereotype.Service;

@Service
public class CartaServicio {

    private final CartaRepository cartaRepository;

    public CartaServicio (CartaRepository cartaRepository) {
        this.cartaRepository = cartaRepository;
    }
}
