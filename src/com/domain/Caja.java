package com.domain;

import java.util.ArrayList;
import java.util.List;

public class Caja implements Pedidos{
    private String nombre;
    private double peso;
    //mi lista de pedidos
    private List<Pedidos> items = new ArrayList<>();

    //constructor

    public Caja(String nombre, double peso) {
        this.nombre = nombre;
        this.peso = peso;
    }

    //getters y setters 
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    //parte que realiza la recursividad natural
    public double getPeso() {
        //declaro variable
        double pesoTotal = this.peso;
        for(Pedidos i : items ) {
            pesoTotal += i.getPeso();
        }
        return pesoTotal;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    //metodos

    @Override
    public void agregar(Pedidos item) {
        //exception
        if(item == null) throw new IllegalArgumentException("Es necesario un item para agregar");
        items.add(item);
        
    }

    @Override
    public void imprimir(String ident) { //recursividad natural
        System.out.println(ident 
            + " - Caja : " + this.nombre
            + " - Peso propio en Kg: " + this.peso
            + " - Peso total en Kg: " + getPeso()
         );

         for (Pedidos i: items) {
            i.imprimir(ident + "    ");
         }
        
    }

    @Override
    public void quitar(Pedidos item) {
        //exception
        if(item == null) throw new IllegalArgumentException("Es necesario un item para quitar");
        items.remove(item);
        
    }

    
    
    
    

}
