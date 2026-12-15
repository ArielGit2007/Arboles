public class Producto {
    private int codigo;
    private String nommbre;
    private float precio;

    public Producto(int codigo, String nommbre, float precio) {
        this.codigo = codigo;
        this.nommbre = nommbre;
        this.precio = precio;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getNommbre() {
        return nommbre;
    }

    public void setNommbre(String nommbre) {
        this.nommbre = nommbre;
    }

    public float getPrecio() {
        return precio;
    }

    public void setPrecio(float precio) {
        this.precio = precio;
    }

    @Override
    public String toString() {
        return "Producto " +
                "codigo: " + codigo +
                ", nommbre: '" + nommbre + '\'' +
                ", precio: " + precio +
                '\n';
    }
}
