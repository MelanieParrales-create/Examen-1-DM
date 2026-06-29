public class Cliente {

    private int idCliente;
    private String nombre;
    private String cedula;
    private String correo;
    private String telefono;
    private boolean esMenor;

    //Constructor
    public Cliente(int idCliente, String nombre, String cedula, String correo, String telefono, boolean esMenor) {
        this.idCliente = idCliente;
        this.nombre = nombre;
        this.cedula = cedula;
        this.correo = correo;
        this.telefono = telefono;
        this.esMenor = esMenor;
    }

    //Getters y Setters
    public int getIdCliente() { return idCliente; }
    public void setIdCliente(int idCliente) { this.idCliente = idCliente; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCedula() { return cedula; }
    public void setCedula(String cedula) { this.cedula = cedula; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public boolean isEsMenor() { return esMenor; }
    public void setEsMenor(boolean esMenor) { this.esMenor = esMenor; }
}