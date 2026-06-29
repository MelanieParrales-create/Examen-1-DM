public class ListaEnlazada<T> {

    // Atributos privados
    private Nodo<T> head;
    private int tamanio;

    // Constructor
    public ListaEnlazada() {
        this.head = null;
        this.tamanio = 0;
    }

    // Agregar nodo al final
    public void agregar(T datos) {
        Nodo<T> nuevo = new Nodo<>(datos);
        if (head == null) {
            head = nuevo;
        } else {
            Nodo<T> actual = head;
            while (actual.getSiguiente() != null) {
                actual = actual.getSiguiente();
            }
            actual.setSiguiente(nuevo);
        }
        tamanio++;
    }

    // Obtener tamanio
    public int getTamanio() { return tamanio; }

    // Verificar si esta vacia
    public boolean estaVacia() { return head == null; }

    // Obtener head
    public Nodo<T> getHead() { return head; }
}