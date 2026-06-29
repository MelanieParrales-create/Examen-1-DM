public class Nodo<T> {

    // Atributos privados
    private T datos;
    private Nodo<T> siguiente;

    // Constructor por defecto
    public Nodo() {}

    // Constructor completo
    public Nodo(T datos) {
        this.datos = datos;
        this.siguiente = null;
    }

    // Getters y Setters
    public T getDatos() { return datos; }
    public void setDatos(T datos) { this.datos = datos; }

    public Nodo<T> getSiguiente() { return siguiente; }
    public void setSiguiente(Nodo<T> siguiente) { this.siguiente = siguiente; }
}