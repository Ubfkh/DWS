package com.example.Proyecto2.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class IdentidadColorDto {

    @NotBlank(message = "Rellena el nombre")
    private String nombre;

    @NotBlank(message = "Indica los colores")
    private String colores;
}
