package org.example.almacen.models.trabajadores;

import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@SuperBuilder
@NoArgsConstructor
public class Camionero extends Trabajador{

    public Camionero (int id, String nombre, String apellido,Empresa empresa, Estancia estancia){
        this.setId(id);
        this.setNombre(nombre);
        this.setApellido(apellido);
        this.setEmpresa(empresa);
        this.setRango(Rango.CAMIONERO);
        this.setEstancia(estancia);
    }

    public void carga(){

    }

}
