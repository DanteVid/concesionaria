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

@Data
public abstract class Carro {

    protected int id;
    protected String marca;
    protected String modelo;
    protected String matricula;
    protected double precioBase;
    protected boolean estado;

    public abstract double calcularPrecioFinal();
}
