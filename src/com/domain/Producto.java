package com.domain;

//clase hoja
public class Producto implements Pedidos {
    String nombre;
    double peso;

    //constructor
    public Producto(String nombre , double peso) {
        if(nombre == null) throw new IllegalArgumentException("El nombre es requerido");
        if(peso < 0) throw new IllegalArgumentException("El peso debe ser mayor a cero ");
        this.nombre = nombre;
        this.peso = peso;
    }

    //getter y setters

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    @Override
    public void agregar(Pedidos item) {
        
        throw new UnsupportedOperationException("Un producto no puede agregar item");
        
    }

    @Override
    public void imprimir(String ident) {
        System.out.println(ident + " - Producto " + this.nombre + " Peso en kg: " + this.peso );
        
        
    }

    @Override
    public void quitar(Pedidos item) {
        
        throw new UnsupportedOperationException("Un producto no puede quitar item");

        
    }

    


}
