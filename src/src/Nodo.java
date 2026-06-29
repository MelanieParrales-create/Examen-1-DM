public class Nodo {

    private Producto dato;
    private Nodo siguiente;


    public Nodo() {
        this.dato = null;
        this.siguiente = null;
    }


    public Nodo(Producto dato) {
        this.dato = dato;
        this.siguiente = null;
    }


    public Nodo(Producto dato, Nodo siguiente) {
        this.dato = dato;
        this.siguiente = siguiente;
    }


    public Producto getDato() { return dato; }
    public Nodo getSiguiente() { return siguiente; }


    public void setDato(Producto dato) { this.dato = dato; }
    public void setSiguiente(Nodo siguiente) { this.siguiente = siguiente; }

    @Override
    public String toString() {
        if (dato != null) {
            return dato.toString();
        }
        return "Nodo vacío";
    }
}