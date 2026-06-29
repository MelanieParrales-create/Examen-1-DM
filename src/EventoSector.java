public class EventoSector {

    // Atributos privados
    private int idEventoSector;
    private double precio;
    private int asientosDisponibles;
    private Evento evento;
    private Sector sector;

    // Constructor
    public EventoSector() {}

    // Constructor
    public EventoSector(int idEventoSector, Evento evento, Sector sector) {
        this.idEventoSector = idEventoSector;
        this.evento = evento;
        this.sector = sector;
    }

    // Constructor
    public EventoSector(int idEventoSector, double precio, int asientosDisponibles,
                        Evento evento, Sector sector) {
        this.idEventoSector = idEventoSector;
        this.precio = precio;
        this.asientosDisponibles = asientosDisponibles;
        this.evento = evento;
        this.sector = sector;
    }

    // Getters y Setters
    public int getIdEventoSector() { return idEventoSector; }
    public void setIdEventoSector(int idEventoSector) { this.idEventoSector = idEventoSector; }

    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }

    public int getAsientosDisponibles() { return asientosDisponibles; }
    public void setAsientosDisponibles(int asientosDisponibles) { this.asientosDisponibles = asientosDisponibles; }

    public Evento getEvento() { return evento; }
    public void setEvento(Evento evento) { this.evento = evento; }

    public Sector getSector() { return sector; }
    public void setSector(Sector sector) { this.sector = sector; }
}