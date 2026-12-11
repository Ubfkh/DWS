package com.example.Proyecto2.controller;

import com.example.Proyecto2.dto.CartaDto;
import com.example.Proyecto2.dto.IdentidadColorDto;
import com.example.Proyecto2.servicio.CartaServicio;
import com.example.Proyecto2.servicio.IdentidadColorServicio;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class CartaController {

    private final CartaServicio cartaServicio;
    private final IdentidadColorServicio identidadColorServicio;

    public CartaController (CartaServicio cartaServicio, IdentidadColorServicio identidadColorServicio){
        this.cartaServicio = cartaServicio;
        this.identidadColorServicio = identidadColorServicio;
    }

    @GetMapping("/cartas")
    public String cartas (Model model){

        model.addAttribute("cartas", cartaServicio.todasCartas());

        return "cartas";
    }

    @GetMapping("/cartas/nuevaCarta")
    public String nuevaCarta (Model model){

        model.addAttribute("cartaDto", new CartaDto());
        model.addAttribute("identidadesColor", identidadColorServicio.todasIdentidades());

        return "nuevaCarta";
    }

    @PostMapping("/cartas/nuevaCarta")
    public String guardarCarta (
            @Valid @ModelAttribute("cartaDto")
            CartaDto dto,
            BindingResult result){

        if (result.hasErrors()){
            return "nuevaCarta";
        }

        cartaServicio.guardar(dto);

        return "cartas";
    }

}
