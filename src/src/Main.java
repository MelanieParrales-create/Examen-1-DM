import java.util.Scanner;

public class Main {

    private Nodo cabeza;

    public Main() {
        this.cabeza = null;
    }

    public void cargarDatosIniciales() {
        System.out.println("\n=== CARGANDO DATOS INICIALES ===\n");

        Alimento arroz = new Alimento("ALI001", "Arroz Blanco", "Granos",
                1.0, 50, 2500.50, "2026-06-20", 30.0,
                "2027-06-20", false);
        agregarProducto(arroz);
        System.out.println("✓ Alimento agregado: Arroz Blanco");

        Alimento pollo = new Alimento("ALI002", "Pollo Fresco", "Cárnicos",
                1.0, 10, 8500.00, "2026-06-25", 7.0,
                "2026-07-02", true);
        agregarProducto(pollo);
        System.out.println(" Alimento agregado: Pollo Fresco");

        Alimento leche = new Alimento("ALI003", "Leche Entera", "Enlatados",
                1.0, 24, 1200.00, "2026-06-24", 5.0,
                "2026-07-10", true);
        agregarProducto(leche);
        System.out.println("✓ Alimento agregado: Leche Entera");

        ProductoMantenimiento detergente = new ProductoMantenimiento("MAN001", "Detergente Ropa",
                "Limpieza hogar", 1.0, 8,
                3500.00, "2026-06-15", 25.0,
                "Detergentes y jabones", false);
        agregarProducto(detergente);
        System.out.println(" Producto de mantenimiento agregado: Detergente Ropa");

        ProductoMantenimiento electricidad = new ProductoMantenimiento("MAN002", "Recibo Electricidad",
                "Servicios básicos", 1.0, 1,
                45000.00, "2026-06-20", 30.0,
                "Electricidad", true);
        agregarProducto(electricidad);
        System.out.println(" Producto de mantenimiento agregado: Recibo Electricidad");

        Alimento alimentoMascotas = new Alimento("ALI004", "Comida para Gatos", "Mascotas",
                1.0, 15, 4200.00, "2026-06-22", 20.0,
                "2027-06-22", false);
        agregarProducto(alimentoMascotas);
        System.out.println(" Alimento agregado: Comida para Gatos");

        System.out.println("\n Datos iniciales cargados exitosamente\n");
    }

    public void agregarProducto(Producto producto) {
        Nodo nuevoNodo = new Nodo(producto);

        if (cabeza == null) {
            cabeza = nuevoNodo;
        } else {
            Nodo temporal = cabeza;
            while (temporal.getSiguiente() != null) {
                temporal = temporal.getSiguiente();
            }
            temporal.setSiguiente(nuevoNodo);
        }
    }

    public void registroManual() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("\n=== REGISTRO MANUAL DE PRODUCTO ===");
        System.out.println("¿Qué tipo de producto desea registrar?");
        System.out.println("1. Alimento");
        System.out.println("2. Producto de Mantenimiento");
        System.out.print("Seleccione opción (1-2): ");

        int tipo = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Ingrese código del producto: ");
        String codigo = scanner.nextLine();
        System.out.print("Ingrese nombre del producto: ");
        String nombre = scanner.nextLine();
        System.out.print("Ingrese unidad de medida (kg, L, unidades, etc): ");
        String unidadStr = scanner.nextLine();
        double unidad = 1.0;
        try {
            unidad = Double.parseDouble(unidadStr);
        } catch (NumberFormatException e) {
            System.out.println("Unidad inválida, se usa 1.0 por defecto");
        }

        System.out.print("Ingrese cantidad en existencia: ");
        int cantidad = scanner.nextInt();
        System.out.print("Ingrese precio de compra (en colones): ");
        double precio = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("Ingrese fecha de compra (YYYY-MM-DD): ");
        String fechaCompra = scanner.nextLine();
        System.out.print("Ingrese tiempo promedio de consumo (en días): ");
        double tiempoConsumo = scanner.nextDouble();
        scanner.nextLine();

        if (tipo == 1) {
            System.out.println("\nCategorías de Alimentos:");
            System.out.println("1. Abarrotes\n2. Granos\n3. Cárnicos\n4. Enlatados\n5. Mascotas\n6. Otro");
            System.out.print("Seleccione categoría (1-6): ");

            String[] categorias = {"", "Abarrotes", "Granos", "Cárnicos", "Enlatados", "Mascotas", "Otro"};
            int catAlimento = scanner.nextInt();
            scanner.nextLine();
            String tipoAlimento = (catAlimento >= 1 && catAlimento <= 6) ? categorias[catAlimento] : "Otro";

            System.out.print("Ingrese fecha de vencimiento (YYYY-MM-DD): ");
            String fechaVencimiento = scanner.nextLine();
            System.out.print("¿Requiere refrigeración? (s/n): ");
            boolean requiereRef = scanner.nextLine().toLowerCase().startsWith("s");

            Alimento alimento = new Alimento(codigo, nombre, tipoAlimento, unidad, cantidad, precio,
                    fechaCompra, tiempoConsumo, fechaVencimiento, requiereRef);
            agregarProducto(alimento);
            System.out.println("\n Alimento registrado exitosamente\n");

        } else if (tipo == 2) {
            System.out.println("\nTipos de Mantenimiento:");
            System.out.println("1. Limpieza hogar\n2. Limpieza personal\n3. Servicios básicos\n4. Servicios no esenciales");
            System.out.print("Seleccione tipo (1-4): ");

            String[] tiposMantenimiento = {"", "Limpieza hogar", "Limpieza personal", "Servicios básicos", "Servicios no esenciales"};
            int tipoMant = scanner.nextInt();
            scanner.nextLine();
            String tipoMantenimiento = (tipoMant >= 1 && tipoMant <= 4) ? tiposMantenimiento[tipoMant] : "Otro";

            System.out.print("Ingrese sub-categoría específica: ");
            String subCategoria = scanner.nextLine();
            System.out.print("¿Es un servicio? (s/n): ");
            boolean esServicio = scanner.nextLine().toLowerCase().startsWith("s");

            ProductoMantenimiento mantenim = new ProductoMantenimiento(codigo, nombre, tipoMantenimiento,
                    unidad, cantidad, precio, fechaCompra,
                    tiempoConsumo, subCategoria, esServicio);
            agregarProducto(mantenim);
            System.out.println("\n Producto de mantenimiento registrado exitosamente\n");
        } else {
            System.out.println("\n Opción inválida\n");
        }
    }

    public Nodo busquedaPersonalizada(String codigo) {
        Nodo temporal = cabeza;

        while (temporal != null) {
            if (temporal.getDato().getCodigo().equalsIgnoreCase(codigo)) {
                return temporal;
            }
            temporal = temporal.getSiguiente();
        }

        return null;
    }

    public Nodo busquedaParcialdosCriterios(String categoria, double precioMin, double precioMax) {
        Nodo primeraCoincidencia = null;
        Nodo ultimoNodo = null;

        Nodo temporal = cabeza;

        while (temporal != null) {
            Producto producto = temporal.getDato();

            if (producto.getCategoria().equalsIgnoreCase(categoria) &&
                    producto.getPrecioCompra() >= precioMin &&
                    producto.getPrecioCompra() <= precioMax) {

                Nodo nuevoNodo = new Nodo(producto);

                if (primeraCoincidencia == null) {
                    primeraCoincidencia = nuevoNodo;
                    ultimoNodo = nuevoNodo;
                } else {
                    ultimoNodo.setSiguiente(nuevoNodo);
                    ultimoNodo = nuevoNodo;
                }
            }

            temporal = temporal.getSiguiente();
        }

        return primeraCoincidencia;
    }

    public void imprimirInventario() {
        if (cabeza == null) {
            System.out.println("\n*** El inventario está vacío ***\n");
            return;
        }

        System.out.println("\n" + "=".repeat(60));
        System.out.println("              INVENTARIO FAMILIAR COMPLETO");
        System.out.println("=".repeat(60) + "\n");

        Nodo temporal = cabeza;
        int contador = 1;

        while (temporal != null) {
            System.out.println("--- PRODUCTO #" + contador + " ---");
            System.out.println(temporal.toString());
            System.out.println();
            temporal = temporal.getSiguiente();
            contador++;
        }
    }

    public void imprimirResultadoBusquedaPersonalizada(String codigo) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("     RESULTADO DE BÚSQUEDA PERSONALIZADA POR CÓDIGO");
        System.out.println("=".repeat(60) + "\n");
        System.out.println("Buscando código: " + codigo);
        System.out.println();

        Nodo resultado = busquedaPersonalizada(codigo);

        if (resultado != null) {
            System.out.println("✓ Producto encontrado:\n");
            System.out.println(resultado.toString());
        } else {
            System.out.println("✗ No se encontró producto con código: " + codigo);
        }
        System.out.println();
    }

    public void imprimirResultadoBusquedaParcial(String categoria, double precioMin, double precioMax) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("  BÚSQUEDA PARCIAL: CATEGORÍA + RANGO DE PRECIO");
        System.out.println("=".repeat(60) + "\n");
        System.out.println("Criterios de búsqueda:");
        System.out.println("  - Categoría: " + categoria);
        System.out.println("  - Rango de precio: ₡" + String.format("%.2f", precioMin) +
                " a ₡" + String.format("%.2f", precioMax));
        System.out.println();

        Nodo resultados = busquedaParcialdosCriterios(categoria, precioMin, precioMax);

        if (resultados != null) {
            System.out.println(" Productos encontrados:\n");
            Nodo temporal = resultados;
            int contador = 1;

            while (temporal != null) {
                System.out.println("--- RESULTADO #" + contador + " ---");
                System.out.println(temporal.toString());
                System.out.println();
                temporal = temporal.getSiguiente();
                contador++;
            }
        } else {
            System.out.println("✗ No se encontraron productos que cumplan con los criterios.");
        }
        System.out.println();
    }

    public void mostrarMenu() {
        Scanner scanner = new Scanner(System.in);
        boolean salir = false;

        while (!salir) {
            System.out.println("\n" + "=".repeat(60));
            System.out.println("          SISTEMA DE INVENTARIO FAMILIAR");
            System.out.println("=".repeat(60));
            System.out.println("\n1. Cargar datos iniciales");
            System.out.println("2. Registrar producto manualmente");
            System.out.println("3. Ver inventario completo");
            System.out.println("4. Búsqueda personalizada (por código)");
            System.out.println("5. Búsqueda parcial (categoría + rango de precio)");
            System.out.println("6. Salir del sistema");
            System.out.print("\nSeleccione opción (1-6): ");

            int opcion = 0;
            try {
                opcion = scanner.nextInt();
                scanner.nextLine();
            } catch (Exception e) {
                System.out.println("\n Opción inválida. Intente nuevamente.");
                scanner.nextLine();
                continue;
            }

            switch (opcion) {
                case 1:
                    cargarDatosIniciales();
                    break;
                case 2:
                    registroManual();
                    break;
                case 3:
                    imprimirInventario();
                    break;
                case 4:
                    System.out.print("\nIngrese el código del producto a buscar: ");
                    String codigo = scanner.nextLine();
                    imprimirResultadoBusquedaPersonalizada(codigo);
                    break;
                case 5:
                    System.out.println("\nOpciones de categoría:");
                    System.out.println("1. Alimentos");
                    System.out.println("2. Mantenimiento");
                    System.out.print("Seleccione categoría (1-2): ");
                    int catOpcion = scanner.nextInt();
                    scanner.nextLine();

                    String categoria = (catOpcion == 1) ? "Alimentos" : "Mantenimiento";

                    System.out.print("Ingrese precio mínimo (en colones): ");
                    double precioMin = scanner.nextDouble();
                    System.out.print("Ingrese precio máximo (en colones): ");
                    double precioMax = scanner.nextDouble();
                    scanner.nextLine();

                    imprimirResultadoBusquedaParcial(categoria, precioMin, precioMax);
                    break;
                case 6:
                    salir = true;
                    System.out.println("\n¡Gracias por usar el Sistema de Inventario Familiar!");
                    System.out.println("¡Hasta pronto!\n");
                    break;
                default:
                    System.out.println("\n Opción inválida. Intente nuevamente.");
            }
        }

        scanner.close();
    }

    public static void main(String[] args) {
        Main sistema = new Main();
        sistema.mostrarMenu();
    }
}