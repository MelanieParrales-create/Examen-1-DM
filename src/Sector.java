public class Sector {

    private int idSector;
    private String nombre;
    private String tipoSector; // 500 / 400 Laterales / 400 Centros / Golden Circle
    private int numSector;
    private int capacidadTotal;
    private int capacidadDiscapacidad;
    private int filaInicialDiscapacidad;

    // Constructor
    public Sector() {}

    // Constructor
    public Sector(int idSector, String nombre, String tipoSector) {
        this.idSector = idSector;
        this.nombre = nombre;
        this.tipoSector = tipoSector;
    }

    // Constructor
    public Sector(int idSector, String nombre, String tipoSector, int numSector,
                  int capacidadTotal, int capacidadDiscapacidad, int filaInicialDiscapacidad) {
        this.idSector = idSector;
        this.nombre = nombre;
        this.tipoSector = tipoSector;
        this.numSector = numSector;
        this.capacidadTotal = capacidadTotal;
        this.capacidadDiscapacidad = capacidadDiscapacidad;
        this.filaInicialDiscapacidad = filaInicialDiscapacidad;
    }

    // Getters y Setters
    public int getIdSector() { return idSector; }
    public void setIdSector(int idSector) { this.idSector = idSector; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getTipoSector() { return tipoSector; }
    public void setTipoSector(String tipoSector) { this.tipoSector = tipoSector; }

    public int getNumSector() { return numSector; }
    public void setNumSector(int numSector) { this.numSector = numSector; }

    public int getCapacidadTotal() { return capacidadTotal; }
    public void setCapacidadTotal(int capacidadTotal) { this.capacidadTotal = capacidadTotal; }

    public int getCapacidadDiscapacidad() { return capacidadDiscapacidad; }
    public void setCapacidadDiscapacidad(int capacidadDiscapacidad) { this.capacidadDiscapacidad = capacidadDiscapacidad; }

    public int getFilaInicialDiscapacidad() { return filaInicialDiscapacidad; }
    public void setFilaInicialDiscapacidad(int filaInicialDiscapacidad) { this.filaInicialDiscapacidad = filaInicialDiscapacidad; }
}