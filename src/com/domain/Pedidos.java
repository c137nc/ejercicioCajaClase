package com.domain;

//component
public interface Pedidos {

    //defino metodos
    String getNombre();
    double getPeso();
    void imprimir(String ident);
    void agregar(Pedidos item);
    void quitar(Pedidos item);


}
