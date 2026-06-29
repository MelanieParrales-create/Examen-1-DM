public class ProductoMantenimiento extends Producto {

    private String tipoMantenimiento;
    private String subCategoria;
    private boolean esServicio;


    public ProductoMantenimiento() {
        super();
        this.tipoMantenimiento = "";
        this.subCategoria = "";
        this.esServicio = false;
    }


    public ProductoMantenimiento(String codigo, String nombre, String tipoMantenimiento) {
        super(codigo, nombre, "Mantenimiento");
        this.tipoMantenimiento = tipoMantenimiento;
        this.subCategoria = "";
        this.esServicio = false;
    }

    public ProductoMantenimiento(String codigo, String nombre, String tipoMantenimiento,
                                 double unidadMedida, int cantidadExistencia,
                                 double precioCompra, String fechaCompra,
                                 double tiempoPromedioConsumo, String subCategoria,
                                 boolean esServicio) {
        super(codigo, nombre, "Mantenimiento", unidadMedida, cantidadExistencia,
                precioCompra, fechaCompra, tiempoPromedioConsumo);
        this.tipoMantenimiento = tipoMantenimiento;
        this.subCategoria = subCategoria;
        this.esServicio = esServicio;
    }


    public String getTipoMantenimiento() { return tipoMantenimiento; }
    public String getSubCategoria() { return subCategoria; }
    public boolean isEsServicio() { return esServicio; }


    public void setTipoMantenimiento(String tipoMantenimiento) { this.tipoMantenimiento = tipoMantenimiento; }
    public void setSubCategoria(String subCategoria) { this.subCategoria = subCategoria; }
    public void setEsServicio(boolean esServicio) { this.esServicio = esServicio; }

    @Override
    public String obtenerDescripcion() {
        return "Mantenimiento - Tipo: " + tipoMantenimiento +
                " | Categoría: " + subCategoria +
                " | Servicio: " + (esServicio ? "Sí" : "No");
    }

    @Override
    public String toString() {
        return "=== PRODUCTO DE MANTENIMIENTO ===\n" +
                super.toString() + "\n" +
                "Tipo de Mantenimiento: " + tipoMantenimiento + "\n" +
                "Sub-Categoría: " + subCategoria + "\n" +
                "Es Servicio: " + (esServicio ? "Sí" : "No") + "\n";
    }
}
