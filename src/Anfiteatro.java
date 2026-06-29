public class Anfiteatro {

    // Atributos privados
    private int idAnfiteatro;
    private String nombre;
    private String ubicacion;
    private int capacidadTotal;
    private double hectareas;

    // Constructor por defecto
    public Anfiteatro() {}

    // Constructor parcializado
    public Anfiteatro(int idAnfiteatro, String nombre) {
        this.idAnfiteatro = idAnfiteatro;
        this.nombre = nombre;
    }

    // Constructor completo
    public Anfiteatro(int idAnfiteatro, String nombre, String ubicacion, int capacidadTotal, double hectareas) {
        this.idAnfiteatro = idAnfiteatro;
        this.nombre = nombre;
        this.ubicacion = ubicacion;
        this.capacidadTotal = capacidadTotal;
        this.hectareas = hectareas;
    }

    // Getters y Setters
    public int getIdAnfiteatro() { return idAnfiteatro; }
    public void setIdAnfiteatro(int idAnfiteatro) { this.idAnfiteatro = idAnfiteatro; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getUbicacion() { return ubicacion; }
    public void setUbicacion(String ubicacion) { this.ubicacion = ubicacion; }

    public int getCapacidadTotal() { return capacidadTotal; }
    public void setCapacidadTotal(int capacidadTotal) { this.capacidadTotal = capacidadTotal; }

    public double getHectareas() { return hectareas; }
    public void setHectareas(double hectareas) { this.hectareas = hectareas; }
}