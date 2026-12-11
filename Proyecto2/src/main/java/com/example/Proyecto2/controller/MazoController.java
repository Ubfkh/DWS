package com.example.Proyecto2.controller;

import com.example.Proyecto2.dto.IdentidadColorDto;
import com.example.Proyecto2.dto.MazoDto;
import com.example.Proyecto2.servicio.MazoServicio;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class MazoController {

    private final MazoServicio mazoServicio;

    public MazoController (MazoServicio mazoServicio){
        this.mazoServicio = mazoServicio;
    }

    @GetMapping("/mazos")
    public String mazos (Model model){

        model.addAttribute("mazos", mazoServicio.todosMazos());

        return "mazos";
    }

    @GetMapping("/mazos/nuevoMazo")
    public String nuevoMazo (Model model){

        model.addAttribute("mazoDto", new MazoDto());

        return "nuevoMazo";
    }

    @PostMapping("/mazos/nuevoMazo")
    public String guardaMazo (
            @Valid @ModelAttribute("mazoDto")
            MazoDto dto,
            BindingResult result) {

        if (result.hasErrors()){
            return "nuevoMazo";
        }

        mazoServicio.guardar(dto);

        return "mazos";
    }
}
