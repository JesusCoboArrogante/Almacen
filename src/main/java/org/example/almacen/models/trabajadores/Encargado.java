package org.example.almacen.models.trabajadores;


import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@SuperBuilder
public class Encargado extends Trabajador{
    public Encargado(int id, String nombre, String apellido, Empresa empresa, Estancia estancia){
        super(
                id,
                nombre,
                apellido,
                empresa,
                Rango.RECEPCION,
                estancia

        );
    }

    public void paletPerdido(){

    }
}
