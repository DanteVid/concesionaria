/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.concesionaria.model;

/**
 *
 * @author Dan
 */

import java.util.ArrayList;
import java.util.List;

public class CarroCombustion extends Carro {

    public CarroCombustion(int id, String marca, String modelo, String matricula,
                           double precioBase, boolean estado,
                           String tipoCombustible) {
        super(id, marca, modelo, matricula, precioBase, estado);
        this.tipoCombustible = tipoCombustible;
        this.mantenimientos = new ArrayList<>();
    }
    
    private String tipoCombustible;
    private List <Mantenimiento> mantenimientos;

    public String getTipoCombustible() {
        return tipoCombustible;
    }

    public void setTipoCombustible(String tipoCombustible) {
        this.tipoCombustible = tipoCombustible;
    }

    public List<Mantenimiento> getMantenimientos() {
        return mantenimientos;
    }

    public void setMantenimientos(List<Mantenimiento> mantenimientos) {
        this.mantenimientos = mantenimientos;
    }
    

    @Override
    public double calcularPrecioFinal() {
        return precioBase + 10000;
    }
}