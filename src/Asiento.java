public class Asiento {

    private int idAsiento;
    private int fila;
    private int numero;
    private boolean esDiscapacidad;
    private String estado; // DISPONIBLE / RESERVADO / VENDIDO

    // Constructor
    public Asiento() {}

    // Constructor
    public Asiento(int idAsiento, int fila, int numero) {
        this.idAsiento = idAsiento;
        this.fila = fila;
        this.numero = numero;
        this.estado = "DISPONIBLE";
    }

    // Constructor
    public Asiento(int idAsiento, int fila, int numero, boolean esDiscapacidad, String estado) {
        this.idAsiento = idAsiento;
        this.fila = fila;
        this.numero = numero;
        this.esDiscapacidad = esDiscapacidad;
        this.estado = estado;
    }

    // Getters y Setters
    public int getIdAsiento() { return idAsiento; }
    public void setIdAsiento(int idAsiento) { this.idAsiento = idAsiento; }

    public int getFila() { return fila; }
    public void setFila(int fila) { this.fila = fila; }

    public int getNumero() { return numero; }
    public void setNumero(int numero) { this.numero = numero; }

    public boolean isEsDiscapacidad() { return esDiscapacidad; }
    public void setEsDiscapacidad(boolean esDiscapacidad) { this.esDiscapacidad = esDiscapacidad; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}