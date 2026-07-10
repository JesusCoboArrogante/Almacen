package org.example.almacen.models.trabajadores;


import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@SuperBuilder
@NoArgsConstructor

public class Encargado extends Trabajador{
    public Encargado(int id, String nombre, String apellido, Estancia estancia){
        this.setId(id);
        this.setNombre(nombre);
        this.setApellido(apellido);
        this.setRango(Rango.ENCARGADO);
        this.setEmpresa(Empresa.EMPRESA);
        this.setEstancia(estancia);
    }

    public void paletPerdido(){

    }
}
