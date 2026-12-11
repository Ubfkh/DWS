package com.example.Proyecto2.controller;

import com.example.Proyecto2.dto.IdentidadColorDto;
import com.example.Proyecto2.model.IdentidadColor;
import com.example.Proyecto2.servicio.IdentidadColorServicio;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class IdentidadColorController {

    private final IdentidadColorServicio identidadColorServicio;

    public IdentidadColorController (IdentidadColorServicio identidadColorServicio){
        this.identidadColorServicio = identidadColorServicio;
    }

    @GetMapping("/identidadesDeColor")
    public String identidadColor (Model model){

        model.addAttribute("identidadesDeColor", identidadColorServicio.todasIdentidades());

        return "identidadesDeColor";
    }

    @GetMapping("/identidadesDeColor/nuevaIdentidadColor")
    public String nuevaIdentidadColor (Model model){
        model.addAttribute("identidadColorDto", new IdentidadColorDto());

        return "nuevaIdentidadColor";
    }

    @PostMapping("/identidadesDeColor/nuevaIdentidadColor")
    public String entregaIdentidadColor (
            @Valid @ModelAttribute("identidadColorDto")
            IdentidadColorDto dto,
            BindingResult result) {
        if (result.hasErrors()){
            return "nuevaIdentidadColor";
        }

        identidadColorServicio.guardar(dto.getNombre(), dto.getColores());

        return "identidadesDeColor";
    }
}
