package org.example.almacen;


import org.example.almacen.models.trabajadores.Empresa;
import org.example.almacen.models.trabajadores.Estancia;
import org.example.almacen.models.trabajadores.Recepcion;

public class AlmacenApplication {
    public static void main(String[] args) {
        System.out.println("Aplicación Almacen iniciada");
        Recepcion trabajador = new Recepcion(
                1,
                "Jesus",
                "Cobo",
                Empresa.GIGROUP,
                Estancia.SECO
        );

        System.out.println(trabajador.toString());
        System.out.println("hola");
    }





}
