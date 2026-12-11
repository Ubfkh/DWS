package com.example.Proyecto2.dto;

import com.example.Proyecto2.model.IdentidadColor;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class CartaDto {

    @NotBlank(message = "Indica el nombre")
    private String name;

    @NotBlank(message = "Rellena el coste de maná")
    private String mana_cost;

    @NotBlank(message = "Rellena la línea de tipo")
    private String type_line;

    private String oracle_text;

    private String power;

    @AssertTrue(message = "La fuerza debe tener un formato válido")
    public boolean powerOK () {
        if (power == null)
            return true;
        return power.matches("^(\\d+|\\*([+-]\\d+)?)$");
    }

    private String toughness;

    @AssertTrue(message = "La resistencia debe ser un formato válido")
    public boolean toughnessOK () {
        if (toughness == null)
            return true;
        return toughness.matches("^(\\d+|\\*([+-]\\d+)?)$");
    }

    @NotNull(message = "Selecciona una identidad de color")
    private byte identidadColor;
}
