/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.concesionaria.model;

/**
 *
 * @author Dan
 */

public class CarroElectrico extends Carro implements IRecargable {

    private float capacidadBateria; 
    private float kilometrajePorCarga;
    
    public CarroElectrico(int id, String marca, String modelo, String matricula,
                          double precioBase, boolean estado,
                          float capacidadBateria, float kilometrajePorCarga) {
        super(id, marca, modelo, matricula, precioBase, estado);
        this.capacidadBateria = capacidadBateria;
        this.kilometrajePorCarga = kilometrajePorCarga;
    }

    public float getCapacidadBateria() {
        return capacidadBateria;
    }

    public void setCapacidadBateria(float capacidadBateria) {
        this.capacidadBateria = capacidadBateria;
    }

    public float getKilometrajePorCarga() {
        return kilometrajePorCarga;
    }

    public void setKilometrajePorCarga(float kilometrajePorCarga) {
        this.kilometrajePorCarga = kilometrajePorCarga;
    }
    

    @Override
    public double calcularPrecioFinal() {
        return precioBase + (capacidadBateria * 20000);
    }

    @Override
    public double calcularTiempoRecarga() {
        return capacidadBateria * 0.5; 
    }
}