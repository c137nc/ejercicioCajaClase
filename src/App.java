import com.domain.Caja;
import com.domain.Pedidos;
import com.domain.Producto;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("\nApp  de envios ===\n");

        //caja raiz
        Pedidos pedidoCompleto = new Caja("Caja de Pedidos completa( Caja Principal", 5);
        //Caja de herramientas 
        Pedidos cajaHerramientas = new Caja("Caja de herramientas ", 1);

        //productos 
        Pedidos martillo = new Producto("Martillo", 0.24);
        Pedidos taladro = new Producto("Taladro", 1);
        Pedidos cinta = new  Producto("Cinta", 0.15);

        //agrego a la caja 
        cajaHerramientas.agregar(cinta);
        cajaHerramientas.agregar(martillo);
        cajaHerramientas.agregar(taladro);
        
        //creo otra caja 
        Pedidos cajaElectronica = new Caja("caja de elementos eletronicos ", 10);
        Pedidos celular = new Producto("Celular A5", 0.50);
        Pedidos cargador = new Producto("Cargador velu  ", 0.35);
        //agrego a caja electro
        cajaElectronica.agregar(cargador);
        cajaElectronica.agregar(celular);

        //agrego otra caja a electro
        Pedidos cajaComponentes = new Caja("Componentes varios", 10);
        Pedidos p1 = new Producto("produ 1", 1);
        Pedidos p2 = new Producto("produ 2", 01);
        cajaComponentes.agregar(p1);
        cajaComponentes.agregar(p2);
        cajaElectronica.agregar(cajaComponentes);
        

        //agrego a caja raiz las cajas anteriores 

        pedidoCompleto.agregar(cajaHerramientas);
        pedidoCompleto.agregar(cajaElectronica);

        pedidoCompleto.imprimir(ident: "");

    }
}
