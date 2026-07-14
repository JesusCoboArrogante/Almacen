package org.example.almacen.models.productos;

import java.time.LocalDate;

public class Producto {
    private int id;
    private int ean;
    private Temperatura temperatura;
    private Tipo tipo;
    private int cantidad;
    private Double pesoUnitario;
    private Double pesoPalet;
    private LocalDate entrega;
    private LocalDate fechaCaducidad;

}
