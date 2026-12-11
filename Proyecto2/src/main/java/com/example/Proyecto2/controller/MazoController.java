package com.example.Proyecto2.controller;

import com.example.Proyecto2.dto.IdentidadColorDto;
import com.example.Proyecto2.dto.MazoDto;
import com.example.Proyecto2.model.Mazo;
import com.example.Proyecto2.servicio.CartaServicio;
import com.example.Proyecto2.servicio.IdentidadColorServicio;
import com.example.Proyecto2.servicio.MazoServicio;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class MazoController {

    private final MazoServicio mazoServicio;
    private final IdentidadColorServicio identidadColorServicio;
    private final CartaServicio cartaServicio;

    public MazoController (MazoServicio mazoServicio, IdentidadColorServicio identidadColorServicio, CartaServicio cartaServicio){

        this.mazoServicio = mazoServicio;
        this.identidadColorServicio = identidadColorServicio;
        this.cartaServicio = cartaServicio;
    }

    @GetMapping("/mazos")
    public String mazos (Model model){

        model.addAttribute("mazos", mazoServicio.todosMazos());

        return "mazos";
    }

    @GetMapping("/mazos/nuevoMazo")
    public String nuevoMazo (Model model){

        model.addAttribute("mazoDto", new MazoDto());
        model.addAttribute("identidadesColor", identidadColorServicio.todasIdentidades());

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

    @GetMapping("/mazos/{id}")
    public String mazoCarta (@PathVariable Long id, Model model){

        Mazo mazo = mazoServicio.findId(id);

        model.addAttribute("mazo", mazo);
        model.addAttribute("cartas", mazo.getCartas());

        return "mazoCartas";
    }

    @GetMapping("/mazos/{id}/add")
    public String formularioAddCarta(@PathVariable long id, Model model) {
        Mazo mazo = mazoServicio.findId(id);
        model.addAttribute("mazo", mazo);
        model.addAttribute("cartas", cartaServicio.todasCartas());
        return "mazoCartaAdd";
    }

    @PostMapping("/mazos/{id}/add")
    public String addCarta(@PathVariable long id, @RequestParam long cartaId) {
        mazoServicio.addCarta(id, cartaId);
        return "redirect:/mazos/" + id;
    }
}
