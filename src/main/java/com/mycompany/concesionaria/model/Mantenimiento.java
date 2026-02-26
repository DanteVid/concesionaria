/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.concesionaria.model;

/**
 *
 * @author Dan
 */
import java.util.Date;


public class Mantenimiento {
    
    public Mantenimiento(int id, Date fecha, String nombreTecnico) {
        this.id = id;
        this.fecha = fecha;
        this.nombreTecnico = nombreTecnico;
    }
    private int id;
    private Date fecha;
    private String nombreTecnico;
}
