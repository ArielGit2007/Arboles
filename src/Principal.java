public class Principal {
    public static void main(String[] args) {
        Arbol a1=new Arbol();
        a1.agregar(new Producto(100,"Papa",2.34));
        a1.agregar(new Producto(50,"Caramelo",2.5));
        a1.agregar(new Producto(80,"Gaseosa",1.35));
        a1.agregar(new Producto(90,"Galleta",3.55));
        a1.agregar(new Producto(40,"Pan",0.95));
        System.out.println(a1.inOrden());
    }
}
