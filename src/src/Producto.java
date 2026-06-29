
public abstract class Producto {

    protected String codigo;
    protected String nombre;
    protected String categoria;
    protected double unidadMedida;
    protected int cantidadExistencia;
    protected double precioCompra;
    protected String fechaCompra;
    protected double tiempoPromedioConsumo;


    public Producto() {
        this.codigo = "";
        this.nombre = "";
        this.categoria = "";
        this.unidadMedida = 0.0;
        this.cantidadExistencia = 0;
        this.precioCompra = 0.0;
        this.fechaCompra = "";
        this.tiempoPromedioConsumo = 0.0;
    }


    public Producto(String codigo, String nombre, String categoria) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.categoria = categoria;
        this.unidadMedida = 0.0;
        this.cantidadExistencia = 0;
        this.precioCompra = 0.0;
        this.fechaCompra = "";
        this.tiempoPromedioConsumo = 0.0;
    }


    public Producto(String codigo, String nombre, String categoria,
                    double unidadMedida, int cantidadExistencia,
                    double precioCompra, String fechaCompra,
                    double tiempoPromedioConsumo) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.categoria = categoria;
        this.unidadMedida = unidadMedida;
        this.cantidadExistencia = cantidadExistencia;
        this.precioCompra = precioCompra;
        this.fechaCompra = fechaCompra;
        this.tiempoPromedioConsumo = tiempoPromedioConsumo;
    }


    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public String getCategoria() { return categoria; }
    public double getUnidadMedida() { return unidadMedida; }
    public int getCantidadExistencia() { return cantidadExistencia; }
    public double getPrecioCompra() { return precioCompra; }
    public String getFechaCompra() { return fechaCompra; }
    public double getTiempoPromedioConsumo() { return tiempoPromedioConsumo; }


    public void setCodigo(String codigo)
    { this.codigo = codigo; }
    public void setNombre(String nombre)
    { this.nombre = nombre; }
    public void setCategoria(String categoria)
    { this.categoria = categoria; }
    public void setUnidadMedida(double unidadMedida)
    { this.unidadMedida = unidadMedida; }
    public void setCantidadExistencia(int cantidadExistencia)
    { this.cantidadExistencia = cantidadExistencia; }
    public void setPrecioCompra(double precioCompra)
    { this.precioCompra = precioCompra; }
    public void setFechaCompra(String fechaCompra)
    { this.fechaCompra = fechaCompra; }
    public void setTiempoPromedioConsumo(double tiempoPromedioConsumo)
    { this.tiempoPromedioConsumo = tiempoPromedioConsumo; }

    public abstract String obtenerDescripcion();

    @Override
    public String toString() {
        return "Código: " + codigo + "\n" +
                "Nombre: " + nombre + "\n" +
                "Categoría: " + categoria + "\n" +
                "Unidad de Medida: " + unidadMedida + "\n" +
                "Cantidad en Existencia: " + cantidadExistencia + "\n" +
                "Precio de Compra: ₡" + String.format("%.2f", precioCompra) + "\n" +
                "Fecha de Compra: " + fechaCompra + "\n" +
                "Tiempo Promedio Consumo (días): " + tiempoPromedioConsumo;
    }
}