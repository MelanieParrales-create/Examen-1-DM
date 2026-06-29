import java.time.LocalDate;
import java.time.LocalTime;

public class Evento {

    private int idEvento;
    private LocalDate fecha;
    private LocalTime horaInicio;
    private LocalTime horaFin;
    private int edadMinima;
    private boolean permitirMenoresAcomp;
    private boolean prohibidoMenores;
    private String empresa;
    private Artista artista;
    private Anfiteatro anfiteatro;

    // Constructor
    public Evento() {}

    // Constructor
    public Evento(int idEvento, LocalDate fecha, Artista artista) {
        this.idEvento = idEvento;
        this.fecha = fecha;
        this.artista = artista;
    }

    // Constructor

    public Evento(int idEvento, LocalDate fecha, LocalTime horaInicio, LocalTime horaFin,
                  int edadMinima, boolean permitirMenoresAcomp, boolean prohibidoMenores,
                  String empresa, Artista artista, Anfiteatro anfiteatro) {
        this.idEvento = idEvento;
        this.fecha = fecha;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
        this.edadMinima = edadMinima;
        this.permitirMenoresAcomp = permitirMenoresAcomp;
        this.prohibidoMenores = prohibidoMenores;
        this.empresa = empresa;
        this.artista = artista;
        this.anfiteatro = anfiteatro;
    }

    // Getters y Setters
    public int getIdEvento() { return idEvento; }
    public void setIdEvento(int idEvento) { this.idEvento = idEvento; }

    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }

    public LocalTime getHoraInicio() { return horaInicio; }
    public void setHoraInicio(LocalTime horaInicio) { this.horaInicio = horaInicio; }

    public LocalTime getHoraFin() { return horaFin; }
    public void setHoraFin(LocalTime horaFin) { this.horaFin = horaFin; }

    public int getEdadMinima() { return edadMinima; }
    public void setEdadMinima(int edadMinima) { this.edadMinima = edadMinima; }

    public boolean isPermitirMenoresAcomp() { return permitirMenoresAcomp; }
    public void setPermitirMenoresAcomp(boolean permitirMenoresAcomp) { this.permitirMenoresAcomp = permitirMenoresAcomp; }

    public boolean isProhibidoMenores() { return prohibidoMenores; }
    public void setProhibidoMenores(boolean prohibidoMenores) { this.prohibidoMenores = prohibidoMenores; }

    public String getEmpresa() { return empresa; }
    public void setEmpresa(String empresa) { this.empresa = empresa; }

    public Artista getArtista() { return artista; }
    public void setArtista(Artista artista) { this.artista = artista; }

    public Anfiteatro getAnfiteatro() { return anfiteatro; }
    public void setAnfiteatro(Anfiteatro anfiteatro) { this.anfiteatro = anfiteatro; }
}