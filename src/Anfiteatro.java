public class Anfiteatro {
    private int idAnfiteatro;
    private String nombre;
    private String ubicacion;
    private int capacidadTotal;
    private double hectareas;

    public Anfiteatro() {
    }

    public Anfiteatro(int idAnfiteatro, String nombre) {
        this.idAnfiteatro = idAnfiteatro;
        this.nombre = nombre;
    }

    public Anfiteatro(int idAnfiteatro, String nombre, String ubicacion, int capacidadTotal, double hectareas) {
        this.idAnfiteatro = idAnfiteatro;
        this.nombre = nombre;
        this.ubicacion = ubicacion;
        this.capacidadTotal = capacidadTotal;
        this.hectareas = hectareas;
    }

    public int getIdAnfiteatro() {
        return this.idAnfiteatro;
    }

    public void setIdAnfiteatro(int idAnfiteatro) {
        this.idAnfiteatro = idAnfiteatro;
    }

    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getUbicacion() {
        return this.ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public int getCapacidadTotal() {
        return this.capacidadTotal;
    }

    public void setCapacidadTotal(int capacidadTotal) {
        this.capacidadTotal = capacidadTotal;
    }

    public double getHectareas() {
        return this.hectareas;
    }

    public void setHectareas(double hectareas) {
        this.hectareas = hectareas;
    }
}
