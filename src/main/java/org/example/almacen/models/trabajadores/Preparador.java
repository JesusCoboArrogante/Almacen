package org.example.almacen.models.trabajadores;



import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@SuperBuilder
@NoArgsConstructor
public class Preparador extends Trabajador{

    public Preparador(int id, String nombre, String apellido, Empresa empresa, Estancia estancia){
        this.setId(id);
        this.setNombre(nombre);
        this.setApellido(apellido);
        this.setEmpresa(empresa);
        this.setRango(Rango.PREPARADO);
        this.setEstancia(estancia);
    }

    public void pedido(){

    }
}




