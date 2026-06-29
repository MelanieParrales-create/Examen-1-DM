public class AdultoAcompanante {
    private int idAdulto;
    private String nombre;
    private String cedula;
    private String telefono;

    public AdultoAcompanante() {
    }

    public AdultoAcompanante(int idAdulto, String nombre) {
        this.idAdulto = idAdulto;
        this.nombre = nombre;
    }

    public AdultoAcompanante(int idAdulto, String nombre, String cedula, String telefono) {
        this.idAdulto = idAdulto;
        this.nombre = nombre;
        this.cedula = cedula;
        this.telefono = telefono;
    }

    public int getIdAdulto() {
        return this.idAdulto;
    }

    public void setIdAdulto(int idAdulto) {
        this.idAdulto = idAdulto;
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

    public String getTelefono() {
        return this.telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
}
