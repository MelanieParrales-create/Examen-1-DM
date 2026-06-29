import java.time.LocalDateTime;

public class Reserva {
    private int idReserva;
    private LocalDateTime fechaReserva;
    private String estado;
    private double total;
    private String metodoPago;
    private Cliente cliente;
    private Boleto boleto;

    public Reserva() {
    }

    public Reserva(int idReserva, Cliente cliente, Boleto boleto) {
        this.idReserva = idReserva;
        this.cliente = cliente;
        this.boleto = boleto;
        this.estado = "RESERVADO";
    }

    public Reserva(int idReserva, LocalDateTime fechaReserva, String estado, double total, String metodoPago, Cliente cliente, Boleto boleto) {
        this.idReserva = idReserva;
        this.fechaReserva = fechaReserva;
        this.estado = estado;
        this.total = total;
        this.metodoPago = metodoPago;
        this.cliente = cliente;
        this.boleto = boleto;
    }

    public int getIdReserva() {
        return this.idReserva;
    }

    public void setIdReserva(int idReserva) {
        this.idReserva = idReserva;
    }

    public LocalDateTime getFechaReserva() {
        return this.fechaReserva;
    }

    public void setFechaReserva(LocalDateTime fechaReserva) {
        this.fechaReserva = fechaReserva;
    }

    public String getEstado() {
        return this.estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public double getTotal() {
        return this.total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public String getMetodoPago() {
        return this.metodoPago;
    }

    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
    }

    public Cliente getCliente() {
        return this.cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Boleto getBoleto() {
        return this.boleto;
    }

    public void setBoleto(Boleto boleto) {
        this.boleto = boleto;
    }
}
