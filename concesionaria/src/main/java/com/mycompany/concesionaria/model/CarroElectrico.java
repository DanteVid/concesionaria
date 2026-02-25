/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.concesionaria.model;

/**
 *
 * @author Dan
 */
import lombok.Data;
import lombok.Getter;
import lombok.Setter;


@Data
public class CarroElectrico extends Carro implements IRecargable {

    private float capacidadBateria; 
    private float kilometrajePorCarga;

    @Override
    public double calcularPrecioFinal() {
        return precioBase + (capacidadBateria * 20000);
    }

    @Override
    public double calcularTiempoRecarga() {
        return capacidadBateria * 0.5; 
    }
}