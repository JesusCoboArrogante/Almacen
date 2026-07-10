package org.example.almacen.models.trabajadores;


import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public abstract class Trabajador {
    private int id;
    private String nombre;
    private String apellido;
    private Empresa empresa;
    private Rango rango;
    private Estancia estancia;
    
}
