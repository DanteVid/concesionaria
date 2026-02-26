package com.mycompany.concesionaria.service;

import com.mycompany.concesionaria.model.Carro;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Dan
 */
public class CarroService 
{
    
    private final List<Carro> carros;
    
     public CarroService() 
     {
        carros = new ArrayList<>();
     }
     
     public void agregarCarro(Carro carro) 
     {
        carros.add(carro);
     }
     
     public List<Carro> listarCarros()     
    {
        return new ArrayList<>(carros);    
    }
     
     public Carro buscarPorPlaca(String placa) 
     {
        for (Carro carro : carros) 
        {
            if (carro.getMatricula().equalsIgnoreCase(placa)) 
            {
                return carro;
            }
        }
        return null;
        
     }
     
     public boolean eliminarCarro(String placa) 
     {
        return carros.removeIf(carro -> carro.getMatricula().equalsIgnoreCase(placa));
     }
     
     
     
    
}
