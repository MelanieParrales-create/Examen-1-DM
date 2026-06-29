import java.time.LocalDateTime;

public class Boleto {
    private int idBoleto;
    private String codigoQR;
    private LocalDateTime fechaEmision;
    private double precio;
    private Cliente cliente;
    private Evento evento;
    private Asiento asiento;

    public Boleto() {
    }

    public Boleto(int idBoleto, Cliente cliente, Evento evento) {
        this.idBoleto = idBoleto;
        this.cliente = cliente;
        this.evento = evento;
    }

    public Boleto(int idBoleto, String codigoQR, LocalDateTime fechaEmision, double precio, Cliente cliente, Evento evento, Asiento asiento) {
        this.idBoleto = idBoleto;
        this.codigoQR = codigoQR;
        this.fechaEmision = fechaEmision;
        this.precio = precio;
        this.cliente = cliente;
        this.evento = evento;
        this.asiento = asiento;
    }

    public int getIdBoleto() {
        return this.idBoleto;
    }

    public void setIdBoleto(int idBoleto) {
        this.idBoleto = idBoleto;
    }

    public String getCodigoQR() {
        return this.codigoQR;
    }

    public void setCodigoQR(String codigoQR) {
        this.codigoQR = codigoQR;
    }

    public LocalDateTime getFechaEmision() {
        return this.fechaEmision;
    }

    public void setFechaEmision(LocalDateTime fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    public double getPrecio() {
        return this.precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public Cliente getCliente() {
        return this.cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Evento getEvento() {
        return this.evento;
    }

    public void setEvento(Evento evento) {
        this.evento = evento;
    }

    public Asiento getAsiento() {
        return this.asiento;
    }

    public void setAsiento(Asiento asiento) {
        this.asiento = asiento;
    }
}
