import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Scanner;

public class main {

    // Listas enlazadas
    static ListaEnlazada<Cliente> listaClientes = new ListaEnlazada<>();
    static ListaEnlazada<Evento> listaEventos = new ListaEnlazada<>();
    static ListaEnlazada<Boleto> listaBoletos = new ListaEnlazada<>();
    static ListaEnlazada<Artista> listaArtistas = new ListaEnlazada<>();
    static ListaEnlazada<Anfiteatro> listaAnfiteatros = new ListaEnlazada<>();

    public static void main(String[] args) {
        cargarDatos();
        Scanner scn = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n=== SISTEMA DE RESERVAS DE CONCIERTOS ===");
            System.out.println("1. Registrar Cliente");
            System.out.println("2. Buscar Boleto por codigo QR");
            System.out.println("3. Buscar Eventos por fecha y genero musical");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = scn.nextInt();
            scn.nextLine();

            switch (opcion) {
                case 1: registrarCliente(scn); break;
                case 2: buscarBoleto(scn); break;
                case 3: buscarEventos(scn); break;
                case 0: System.out.println("Saliendo..."); break;
                default: System.out.println("Opcion invalida");
            }
        } while (opcion != 0);

        scn.close();
    }

    // ===================== CARGA INICIAL =====================
    public static void cargarDatos() {

        // Artistas
        Artista a1 = new Artista(1, "Bad Bunny", "Reggaeton", "Puertorriqueño");
        Artista a2 = new Artista(2, "Coldplay", "Pop Rock", "Britanico");
        Artista a3 = new Artista(3, "Ozuna", "Reggaeton", "Puertorriqueño");
        Artista a4 = new Artista(4, "Metallica", "Metal", "Estadounidense");
        Artista a5 = new Artista(5, "Karol G", "Reggaeton", "Colombiana");
        listaArtistas.agregar(a1);
        listaArtistas.agregar(a2);
        listaArtistas.agregar(a3);
        listaArtistas.agregar(a4);
        listaArtistas.agregar(a5);

        // Anfiteatros
        Anfiteatro anf1 = new Anfiteatro(1, "Anfiteatro A", "Zona Norte", 6350, 1.5);
        Anfiteatro anf2 = new Anfiteatro(2, "Anfiteatro B", "Zona Sur", 6350, 1.5);
        Anfiteatro anf3 = new Anfiteatro(3, "Anfiteatro C", "Zona Este", 6350, 1.5);
        Anfiteatro anf4 = new Anfiteatro(4, "Anfiteatro D", "Zona Oeste", 6350, 1.5);
        listaAnfiteatros.agregar(anf1);
        listaAnfiteatros.agregar(anf2);
        listaAnfiteatros.agregar(anf3);
        listaAnfiteatros.agregar(anf4);

        // Eventos
        Evento e1 = new Evento(1, LocalDate.of(2026, 7, 10), LocalTime.of(20, 0), LocalTime.of(23, 0), 0, true, false, "EventosCR", a1, anf1);
        Evento e2 = new Evento(2, LocalDate.of(2026, 7, 15), LocalTime.of(19, 0), LocalTime.of(22, 0), 0, true, false, "LiveNation", a2, anf2);
        Evento e3 = new Evento(3, LocalDate.of(2026, 8, 1), LocalTime.of(21, 0), LocalTime.of(23, 0), 18, false, true, "EventosCR", a4, anf3);
        Evento e4 = new Evento(4, LocalDate.of(2026, 8, 20), LocalTime.of(20, 0), LocalTime.of(23, 0), 0, true, false, "LiveNation", a3, anf1);
        Evento e5 = new Evento(5, LocalDate.of(2026, 9, 5), LocalTime.of(19, 0), LocalTime.of(22, 0), 0, true, false, "EventosCR", a5, anf4);
        listaEventos.agregar(e1);
        listaEventos.agregar(e2);
        listaEventos.agregar(e3);
        listaEventos.agregar(e4);
        listaEventos.agregar(e5);

        // Clientes
        Cliente c1 = new Cliente(1, "Juan Perez", "101110111", LocalDate.of(1990, 5, 10), "juan@gmail.com", "88881111", false, null);
        Cliente c2 = new Cliente(2, "Maria Lopez", "202220222", LocalDate.of(2008, 3, 15), "maria@gmail.com", "88882222", true, new AdultoAcompanante(1, "Carlos Lopez", "303330333", "88883333"));
        Cliente c3 = new Cliente(3, "Pedro Mora", "404440444", LocalDate.of(1985, 8, 20), "pedro@gmail.com", "88884444", false, null);
        Cliente c4 = new Cliente(4, "Ana Ruiz", "505550555", LocalDate.of(1995, 1, 25), "ana@gmail.com", "88885555", false, null);
        Cliente c5 = new Cliente(5, "Luis Castro", "606660666", LocalDate.of(2009, 6, 30), "luis@gmail.com", "88886666", true, new AdultoAcompanante(2, "Sofia Castro", "707770777", "88887777"));
        listaClientes.agregar(c1);
        listaClientes.agregar(c2);
        listaClientes.agregar(c3);
        listaClientes.agregar(c4);
        listaClientes.agregar(c5);

        // Boletos
        Asiento as1 = new Asiento(1, 1, 10, false, "VENDIDO");
        Asiento as2 = new Asiento(2, 2, 15, false, "VENDIDO");
        Asiento as3 = new Asiento(3, 1, 5, true, "VENDIDO");
        Asiento as4 = new Asiento(4, 3, 20, false, "VENDIDO");
        Asiento as5 = new Asiento(5, 2, 8, false, "VENDIDO");

        Boleto b1 = new Boleto(1, "QR-001", LocalDateTime.now(), 50000, c1, e1, as1);
        Boleto b2 = new Boleto(2, "QR-002", LocalDateTime.now(), 75000, c2, e2, as2);
        Boleto b3 = new Boleto(3, "QR-003", LocalDateTime.now(), 45000, c3, e3, as3);
        Boleto b4 = new Boleto(4, "QR-004", LocalDateTime.now(), 60000, c4, e4, as4);
        Boleto b5 = new Boleto(5, "QR-005", LocalDateTime.now(), 55000, c5, e5, as5);
        listaBoletos.agregar(b1);
        listaBoletos.agregar(b2);
        listaBoletos.agregar(b3);
        listaBoletos.agregar(b4);
        listaBoletos.agregar(b5);

        System.out.println("Datos cargados correctamente.");
    }

    // ===================== REGISTRO MANUAL =====================
    public static void registrarCliente(Scanner scn) {
        System.out.println("\n=== REGISTRO DE CLIENTE ===");

        System.out.print("ID: ");
        int id = scn.nextInt();
        scn.nextLine();

        System.out.print("Nombre: ");
        String nombre = scn.nextLine();

        System.out.print("Cedula: ");
        String cedula = scn.nextLine();

        System.out.print("Correo: ");
        String correo = scn.nextLine();

        System.out.print("Telefono: ");
        String telefono = scn.nextLine();

        System.out.print("Edad: ");
        int edad = scn.nextInt();
        scn.nextLine();

        boolean esMenor = edad < 18;
        AdultoAcompanante acompanante = null;

        if (esMenor) {
            System.out.println("El cliente es menor de edad, se requiere acompanante.");
            System.out.print("Nombre del acompanante: ");
            String nombreAcomp = scn.nextLine();
            System.out.print("Cedula del acompanante: ");
            String cedulaAcomp = scn.nextLine();
            System.out.print("Telefono del acompanante: ");
            String telefonoAcomp = scn.nextLine();
            acompanante = new AdultoAcompanante(1, nombreAcomp, cedulaAcomp, telefonoAcomp);
        } else {
            System.out.println("Cliente mayor de edad, no requiere acompanante.");
        }

        Cliente nuevo = new Cliente(id, nombre, cedula, LocalDate.now(), correo, telefono, esMenor, acompanante);
        listaClientes.agregar(nuevo);
        System.out.println("Cliente registrado correctamente.");
    }

    // ===================== BUSQUEDA PERSONALIZADA =====================
    public static void buscarBoleto(Scanner scn) {
        System.out.print("\nIngrese codigo QR del boleto: ");
        String codigo = scn.nextLine();

        Nodo<Boleto> actual = listaBoletos.getHead();
        while (actual != null) {
            if (actual.getDatos().getCodigoQR().equalsIgnoreCase(codigo)) {
                Boleto b = actual.getDatos();
                System.out.println("\n=== BOLETO ENCONTRADO ===");
                System.out.println("ID Boleto: " + b.getIdBoleto());
                System.out.println("Codigo QR: " + b.getCodigoQR());
                System.out.println("Cliente: " + b.getCliente().getNombre());
                System.out.println("Evento: " + b.getEvento().getEmpresa());
                System.out.println("Asiento Fila: " + b.getAsiento().getFila() + " Numero: " + b.getAsiento().getNumero());
                System.out.println("Precio: " + b.getPrecio());
                return;
            }
            actual = actual.getSiguiente();
        }
        System.out.println("Boleto no encontrado.");
    }

    // ===================== BUSQUEDA PARCIAL =====================
    public static void buscarEventos(Scanner scn) {
        System.out.print("\nIngrese fecha inicio (YYYY-MM-DD): ");
        LocalDate fechaInicio = LocalDate.parse(scn.nextLine());

        System.out.print("Ingrese fecha fin (YYYY-MM-DD): ");
        LocalDate fechaFin = LocalDate.parse(scn.nextLine());

        System.out.print("Ingrese genero musical: ");
        String genero = scn.nextLine();

        System.out.println("\n=== EVENTOS ENCONTRADOS ===");
        Nodo<Evento> actual = listaEventos.getHead();
        boolean encontrado = false;

        while (actual != null) {
            Evento e = actual.getDatos();
            boolean enRango = !e.getFecha().isBefore(fechaInicio) && !e.getFecha().isAfter(fechaFin);
            boolean mismoGenero = e.getArtista().getGeneroMusical().equalsIgnoreCase(genero);

            if (enRango && mismoGenero) {
                System.out.println("ID Evento: " + e.getIdEvento());
                System.out.println("Fecha: " + e.getFecha());
                System.out.println("Artista: " + e.getArtista().getNombre());
                System.out.println("Genero: " + e.getArtista().getGeneroMusical());
                System.out.println("Empresa: " + e.getEmpresa());
                System.out.println("-------------------------");
                encontrado = true;
            }
            actual = actual.getSiguiente();
        }

        if (!encontrado) {
            System.out.println("No se encontraron eventos con esos criterios.");
        }
    }
}