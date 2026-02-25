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
import lombok.Data;

@Data
public class Mantenimiento {
    private int id;
    private Date fecha;
    private String nombreTecnico;
}
