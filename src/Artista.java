public class Artista {

    private int idArtista;
    private String nombre;
    private String generoMusical;
    private String nacionalidad;

    // Constructor
    public Artista() {}

    // Constructor
    public Artista(int idArtista, String nombre) {
        this.idArtista = idArtista;
        this.nombre = nombre;
    }

    // Constructor
    public Artista(int idArtista, String nombre, String generoMusical, String nacionalidad) {
        this.idArtista = idArtista;
        this.nombre = nombre;
        this.generoMusical = generoMusical;
        this.nacionalidad = nacionalidad;
    }

    // Getters y Setters
    public int getIdArtista() { return idArtista; }
    public void setIdArtista(int idArtista) { this.idArtista = idArtista; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getGeneroMusical() { return generoMusical; }
    public void setGeneroMusical(String generoMusical) { this.generoMusical = generoMusical; }

    public String getNacionalidad() { return nacionalidad; }
    public void setNacionalidad(String nacionalidad) { this.nacionalidad = nacionalidad; }
}