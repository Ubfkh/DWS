package com.example.Proyecto2.servicio;

import com.example.Proyecto2.dto.MazoDto;
import com.example.Proyecto2.model.Carta;
import com.example.Proyecto2.model.IdentidadColor;
import com.example.Proyecto2.model.Mazo;
import com.example.Proyecto2.repository.CartaRepository;
import com.example.Proyecto2.repository.IdentidadColorRepository;
import com.example.Proyecto2.repository.MazoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class MazoServicio {

    private final MazoRepository mazoRepository;
    private final IdentidadColorRepository identidadColorRepository;
    private final CartaRepository cartaRepository;

    public MazoServicio (MazoRepository mazoRepository, IdentidadColorRepository identidadColorRepository, CartaRepository cartaRepository){
        this.mazoRepository = mazoRepository;
        this.identidadColorRepository = identidadColorRepository;
        this.cartaRepository = cartaRepository;
    }

    public List<Mazo> todosMazos () {
        List<Mazo> lista = mazoRepository.findAll();

        return lista;
    }

    public void guardar (MazoDto dto){

        Mazo mazo = new Mazo();

        mazo.setNombre(dto.getNombre());
        IdentidadColor identidadColor = identidadColorRepository
                .findById(dto.getIdentidadColor())
                .orElseThrow(() -> new RuntimeException(
                        "No se ha encontrado la identidad de color"));

        mazo.setIdentidadColor(identidadColor);

        mazoRepository.save(mazo);
    }

    public Mazo findId (long id){
        return mazoRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Mazo no encontrado"));
    }

    public void addCarta(long mazoId, long cartaId) {
        Mazo mazo = mazoRepository.findById(mazoId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Mazo no encontrado"));

        Carta carta = cartaRepository.findById(cartaId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Carta no encontrada"));

        mazo.getCartas().add(carta);
        mazoRepository.save(mazo);
    }
}
