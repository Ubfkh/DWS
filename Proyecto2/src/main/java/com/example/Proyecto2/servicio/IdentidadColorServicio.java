package com.example.Proyecto2.servicio;

import com.example.Proyecto2.model.IdentidadColor;
import com.example.Proyecto2.repository.CartaRepository;
import com.example.Proyecto2.repository.IdentidadColorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IdentidadColorServicio {

    private final IdentidadColorRepository identidadColorRepository;

    public IdentidadColorServicio (IdentidadColorRepository identidadColorRepository){
        this.identidadColorRepository = identidadColorRepository;
    }

    public List<IdentidadColor> todasIdentidades () {

        List<IdentidadColor> lista = identidadColorRepository.findAll();

        return lista;
    }

    public void guardar (String nombre, String colores) {

        IdentidadColor identidadColor = new IdentidadColor();

        identidadColor.setNombre(nombre);
        identidadColor.setColores(colores);

        identidadColorRepository.save(identidadColor);
    }
}
