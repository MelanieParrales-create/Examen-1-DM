import java.time.LocalDate;

public class Cliente {
    private int idCliente;
    private String nombre;
    private String cedula;
    private LocalDate fechaNacimiento;
    private String correo;
    private String telefono;
    private boolean esMenor;
    private AdultoAcompanante acompanante;

    public Cliente() {
    }

    public Cliente(int idCliente, String nombre, String cedula) {
        this.idCliente = idCliente;
        this.nombre = nombre;
        this.cedula = cedula;
    }

    public Cliente(int idCliente, String nombre, String cedula, LocalDate fechaNacimiento, String correo, String telefono, boolean esMenor, AdultoAcompanante acompanante) {
        this.idCliente = idCliente;
        this.nombre = nombre;
        this.cedula = cedula;
        this.fechaNacimiento = fechaNacimiento;
        this.correo = correo;
        this.telefono = telefono;
        this.esMenor = esMenor;
        this.acompanante = acompanante;
    }

    public int getIdCliente() {
        return this.idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCedula() {
        return this.cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public LocalDate getFechaNacimiento() {
        return this.fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getCorreo() {
        return this.correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getTelefono() {
        return this.telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public boolean isEsMenor() {
        return this.esMenor;
    }

    public void setEsMenor(boolean esMenor) {
        this.esMenor = esMenor;
    }

    public AdultoAcompanante getAcompanante() {
        return this.acompanante;
    }

    public void setAcompanante(AdultoAcompanante acompanante) {
        this.acompanante = acompanante;
    }
}
