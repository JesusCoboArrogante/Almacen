package org.example.almacen.models.trabajadores;


import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

import java.util.Random;

@ToString(callSuper = true)
@NoArgsConstructor
@SuperBuilder
public abstract class Trabajador {
    private int id;
    private String nombre;
    private String apellido;
    private Empresa empresa;
    private Rango rango;
    private Estancia estancia;
    private int usuario;
    private int contrasena;

    public Trabajador (int id, String nombre, String apellido, Empresa empresa, Rango rango, Estancia estancia){
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.empresa = empresa;
        this.rango = rango;
        this.estancia = estancia;
        this.usuario = generate(99999,10000);
        this.contrasena = generate(999, 100);
    }

    //funcion que devuelve un numero entero entr 10000 y 99999 para el usuario y 100 a 999 para la contrasena
    public int generate(int maximo, int minimo ){
        Random numeroRandom = new Random();
                int numer =  numeroRandom.nextInt(maximo) + minimo;
            return numer;

    }





}
