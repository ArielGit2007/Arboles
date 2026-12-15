public class Arbol {
    private NodoArbol raiz;

    private void agregar(NodoArbol actual, Producto dato){
        if(dato.getCodigo()<actual.getDato().getCodigo()){
            if(actual.getIzquierdo()==null){
                actual.setIzquierdo(new NodoArbol(dato));
            }
            else{
                agregar(actual.getIzquierdo(),dato);
            }
        }
        else{
            if(actual.getDerecho()==null){
                actual.setDerecho(new NodoArbol(dato));
            }
            else{
                agregar(actual.getDerecho(),dato);
            }
        }
    }

    public void agregar(Producto dato){
        if(raiz==null){
            raiz=new NodoArbol(dato);
        }
        else{
            agregar(raiz,dato);
        }
    }

    private String inOrden(NodoArbol actual) {
        if (actual != null) {
            return inOrden(actual.getIzquierdo()) + " "
                    + actual.getDato().toString() + " "
                    + inOrden(actual.getDerecho());
        } else {
            return "";
        }
    }


    public String inOrden(){
        if(raiz==null){
            return "Arbol Vacio";
        }
        else{
            return inOrden(raiz);
        }
    }
}
