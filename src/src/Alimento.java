public class Alimento extends Producto {

    private String tipoAlimento;
    private String fechaVencimiento;
    private boolean requiereRefrigeracion;

    // Constructor 1: Por defecto
    public Alimento() {
        super();
        this.tipoAlimento = "";
        this.fechaVencimiento = "";
        this.requiereRefrigeracion = false;
    }

    // Constructor 2: Parcializado
    public Alimento(String codigo, String nombre, String tipoAlimento) {
        super(codigo, nombre, "Alimentos");
        this.tipoAlimento = tipoAlimento;
        this.fechaVencimiento = "";
        this.requiereRefrigeracion = false;
    }

    // Constructor 3: Completo
    public Alimento(String codigo, String nombre, String tipoAlimento,
                    double unidadMedida, int cantidadExistencia,
                    double precioCompra, String fechaCompra,
                    double tiempoPromedioConsumo, String fechaVencimiento,
                    boolean requiereRefrigeracion) {
        super(codigo, nombre, "Alimentos", unidadMedida, cantidadExistencia,
                precioCompra, fechaCompra, tiempoPromedioConsumo);
        this.tipoAlimento = tipoAlimento;
        this.fechaVencimiento = fechaVencimiento;
        this.requiereRefrigeracion = requiereRefrigeracion;
    }

    // Getters
    public String getTipoAlimento() { return tipoAlimento; }
    public String getFechaVencimiento() { return fechaVencimiento; }
    public boolean isRequiereRefrigeracion() { return requiereRefrigeracion; }

    // Setters
    public void setTipoAlimento(String tipoAlimento) { this.tipoAlimento = tipoAlimento; }
    public void setFechaVencimiento(String fechaVencimiento) { this.fechaVencimiento = fechaVencimiento; }
    public void setRequiereRefrigeracion(boolean requiereRefrigeracion) { this.requiereRefrigeracion = requiereRefrigeracion; }

    @Override
    public String obtenerDescripcion() {
        return "Alimento - Tipo: " + tipoAlimento +
                " | Refrigeración: " + (requiereRefrigeracion ? "Sí" : "No");
    }

    @Override
    public String toString() {
        return "=== ALIMENTO ===\n" +
                super.toString() + "\n" +
                "Tipo de Alimento: " + tipoAlimento + "\n" +
                "Fecha de Vencimiento: " + fechaVencimiento + "\n" +
                "Requiere Refrigeración: " + (requiereRefrigeracion ? "Sí" : "No") + "\n";
    }
}
