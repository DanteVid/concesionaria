/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.concesionaria.model;

/**
 *
 * @author Dan
 */

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;


@Data
@AllArgsConstructor
public class CarroCombustion extends Carro {

    private String tipoCombustible;
    private List <Mantenimiento> mantenimientos;

    @Override
    public double calcularPrecioFinal() {
        return precioBase + 10000;
    }
}