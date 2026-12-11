package com.example.Proyecto2.servicio;

import com.example.Proyecto2.dto.CartaDto;
import com.example.Proyecto2.model.Carta;
import com.example.Proyecto2.model.IdentidadColor;
import com.example.Proyecto2.repository.CartaRepository;
import com.example.Proyecto2.repository.IdentidadColorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CartaServicio {

    private final CartaRepository cartaRepository;
    private final IdentidadColorRepository identidadColorRepository;

    public CartaServicio (CartaRepository cartaRepository, IdentidadColorRepository identidadColorRepository) {
        this.cartaRepository = cartaRepository;
        this.identidadColorRepository = identidadColorRepository;
    }

    public List<Carta> todasCartas () {
        List<Carta> lista = cartaRepository.findAll();

        return lista;
    }

    public void guardar (CartaDto cartaDto ) {
        Carta carta = new Carta();

        carta.setName(cartaDto.getName());
        carta.setMana_cost(cartaDto.getMana_cost());
        carta.setType_line(cartaDto.getType_line());
        carta.setOracle_text(cartaDto.getOracle_text());
        carta.setPower(cartaDto.getPower());
        carta.setToughness(cartaDto.getToughness());

        IdentidadColor identidadColor = identidadColorRepository
                .findById(cartaDto.getIdentidadColor())
                .orElseThrow(() -> new RuntimeException(
                        "No se ha encontrado la identidad de color"));

        carta.setIdentidadColor(identidadColor);

        cartaRepository.save(carta);
    }
}
