package com.example.Proyecto2.dto;

import com.example.Proyecto2.model.Carta;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class MazoDto {

    @NotBlank(message = "El mazo tiene que tener un nombre")
    private String nombre;

    @NotNull(message = "Selecciona una identidad de color")
    private byte identidadColor;
}
