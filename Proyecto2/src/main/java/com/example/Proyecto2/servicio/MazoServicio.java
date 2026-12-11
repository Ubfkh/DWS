package com.example.Proyecto2.servicio;

import com.example.Proyecto2.dto.MazoDto;
import com.example.Proyecto2.model.Mazo;
import com.example.Proyecto2.repository.MazoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MazoServicio {

    private final MazoRepository mazoRepository;

    public MazoServicio (MazoRepository mazoRepository){
        this.mazoRepository = mazoRepository;
    }

    public List<Mazo> todosMazos () {
        List<Mazo> lista = mazoRepository.findAll();

        return lista;
    }

    public void guardar (MazoDto dto){

        Mazo mazo = new Mazo();

        mazo.setNombre(dto.getNombre());

        mazoRepository.save(mazo);
    }
}
