package org.example.almacen.models.trabajadores;

import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@NoArgsConstructor
@SuperBuilder
public class Espedicion extends Trabajador{

    public Espedicion(int id, String nombre, String apellido, Empresa empresa, Estancia estancia){
        this.setId(id);
        this.setNombre(nombre);
        this.setApellido(apellido);
        this.setEmpresa(empresa);
        this.setRango(Rango.EXPEDICION);
        this.setEstancia(estancia);
    }


}
