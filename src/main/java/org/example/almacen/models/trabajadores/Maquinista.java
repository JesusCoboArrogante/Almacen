package org.example.almacen.models.trabajadores;

import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@SuperBuilder
@NoArgsConstructor
public class Maquinista extends Trabajador{
    public Maquinista(int id, String nombre, String apellido, Empresa empresa, Estancia estancia){
        this.setId(id);
        this.setNombre(nombre);
        this.setApellido(apellido);
        this.setRango(Rango.MAQUINISTA);
        this.setEmpresa(empresa);
        this.setEstancia(estancia);
    }

    public void ubicar(){

    }

    public void reponer(){

    }
}
