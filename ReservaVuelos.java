package reservavuelos;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * Sistema de reserva de vuelos - Taller 2 (Fundamentos de Programación).
 * Usa: estructuras de selección (if, switch), de repetición (while, do-while)
 * y funciones (métodos).
 */
public class ReservaVuelos {

    // ===== 1. CONSTANTES (reglas del sistema) =====
    static final int ASIENTOS_TOTALES = 10;      // a. asientos del avión
    static final int HORA_INICIO_RESERVAS = 6;   // b. se puede reservar desde las 06:00
    static final int HORA_FIN_RESERVAS = 20;     // b. hasta antes de las 20:00
    static final int MAX_MALETAS = 2;            // d. máximo de maletas por pasajero
    static final double PESO_MAX_KG = 30.0;      // d. peso total máximo en kg

    // ===== 2. VARIABLES COMPARTIDAS =====
    static int asientosDisponibles = ASIENTOS_TOTALES;
    static ArrayList<String> reservas = new ArrayList<>();

    // ===== 3. PROGRAMA PRINCIPAL =====
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;

        System.out.println("==========================================");
        System.out.println("   BIENVENIDO AL SISTEMA DE RESERVA DE VUELOS");
        System.out.println("==========================================");

        do {
            mostrarMenu();
            opcion = leerEntero(sc, "Elija una opción: ", 1, 4);

            switch (opcion) {
                case 1:
                    reservarVuelo(sc);
                    break;
                case 2:
                    System.out.println("\nAsientos disponibles: " + asientosDisponibles
                            + " de " + ASIENTOS_TOTALES);
                    break;
                case 3:
                    mostrarReservas();
                    break;
                case 4:
                    System.out.println("\nGracias por usar el sistema. ¡Buen viaje!");
                    break;
            }
        } while (opcion != 4);

        sc.close();
    }

    // ===== 4. FUNCIONES DEL MENÚ =====
    static void mostrarMenu() {
        System.out.println("\n------------- MENÚ PRINCIPAL -------------");
        System.out.println("1. Reservar un vuelo");
        System.out.println("2. Ver asientos disponibles");
        System.out.println("3. Ver reservas realizadas");
        System.out.println("4. Salir");
        System.out.println("------------------------------------------");
    }

    static void mostrarReservas() {
        if (reservas.isEmpty()) {
            System.out.println("\nAún no hay reservas registradas.");
        } else {
            System.out.println("\n=== RESERVAS REALIZADAS ===");
            for (int i = 0; i < reservas.size(); i++) {
                System.out.println((i + 1) + ". " + reservas.get(i));
            }
        }
    }

    // ===== 5. FUNCIÓN PRINCIPAL DE LA RESERVA =====
    static void reservarVuelo(Scanner sc) {
        System.out.println("\n=== NUEVA RESERVA ===");

        // a. Restricción de asientos
        if (asientosDisponibles == 0) {
            System.out.println("Lo sentimos, el vuelo está lleno. No hay asientos disponibles.");
            return;
        }

        // b. Restricción de horario
        int hora = leerEntero(sc, "Ingrese la hora actual (0 a 23): ", 0, 23);
        if (hora < HORA_INICIO_RESERVAS || hora >= HORA_FIN_RESERVAS) {
            System.out.println("Las reservas solo se pueden hacer de " + HORA_INICIO_RESERVAS
                    + ":00 a " + HORA_FIN_RESERVAS + ":00. Intente en otro horario.");
            return;
        }

        // Datos del pasajero
        String nombre = leerTexto(sc, "Nombre completo del pasajero: ");
        String cedula = leerCedula(sc);
        int edad = leerEntero(sc, "Edad del pasajero: ", 0, 120);

        System.out.println("\nTipos de boleto:");
        System.out.println("1. Económico");
        System.out.println("2. Ejecutivo");
        System.out.println("3. Primera clase");
        int tipoBoleto = leerEntero(sc, "Elija el tipo de boleto: ", 1, 3);

        // c. Ruta según el tipo de boleto
        String nombreBoleto = obtenerNombreBoleto(tipoBoleto);
        String ruta = obtenerRuta(tipoBoleto);

        // d. Restricción de equipaje (se repite hasta que sea válido)
        int maletas;
        double peso;
        boolean equipajeValido;
        do {
            System.out.println("\nEquipaje permitido: máximo " + MAX_MALETAS
                    + " maletas y " + PESO_MAX_KG + " kg en total.");
            maletas = leerEntero(sc, "Cantidad de maletas: ", 0, 20);
            if (maletas > 0) {
                peso = leerDecimal(sc, "Peso total de las maletas (kg): ");
            } else {
                peso = 0;
            }
            equipajeValido = validarEquipaje(maletas, peso);
        } while (!equipajeValido);

        // Se confirma la reserva
        int numeroAsiento = ASIENTOS_TOTALES - asientosDisponibles + 1;
        asientosDisponibles--;

        String resumen = nombre + " | Cédula: " + cedula + " | Boleto: " + nombreBoleto
                + " | Asiento: " + numeroAsiento + " | Ruta: " + ruta;
        reservas.add(resumen);

        mostrarComprobante(nombre, cedula, edad, nombreBoleto, ruta, numeroAsiento, maletas, peso);
    }

    // ===== 6. FUNCIONES DE REGLAS =====
    static String obtenerNombreBoleto(int tipoBoleto) {
        switch (tipoBoleto) {
            case 1:
                return "Económico";
            case 2:
                return "Ejecutivo";
            default:
                return "Primera clase";
        }
    }

    static String obtenerRuta(int tipoBoleto) {
        switch (tipoBoleto) {
            case 1:
                return "Guayaquil -> Quito";
            case 2:
                return "Guayaquil -> Quito -> Lima";
            default:
                return "Guayaquil -> Quito -> Lima -> Madrid";
        }
    }

    static boolean validarEquipaje(int maletas, double peso) {
        if (maletas > MAX_MALETAS) {
            System.out.println("ERROR: solo se permiten " + MAX_MALETAS + " maletas por pasajero.");
            return false;
        }
        if (peso > PESO_MAX_KG) {
            System.out.println("ERROR: el peso máximo permitido es " + PESO_MAX_KG + " kg.");
            return false;
        }
        return true;
    }

    static void mostrarComprobante(String nombre, String cedula, int edad, String boleto,
            String ruta, int asiento, int maletas, double peso) {
        System.out.println("\n****** RESERVA CONFIRMADA ******");
        System.out.println("Pasajero : " + nombre);
        System.out.println("Cédula   : " + cedula);
        System.out.println("Edad     : " + edad + " años");
        System.out.println("Boleto   : " + boleto);
        System.out.println("Ruta     : " + ruta);
        System.out.println("Asiento  : N° " + asiento);
        System.out.println("Equipaje : " + maletas + " maleta(s), " + peso + " kg");
        System.out.println("Asientos que quedan: " + asientosDisponibles);
        System.out.println("********************************");
    }

    // ===== 7. FUNCIONES PARA LEER DATOS SIN QUE EL PROGRAMA SE CAIGA =====
    static int leerEntero(Scanner sc, String mensaje, int minimo, int maximo) {
        while (true) {
            System.out.print(mensaje);
            if (sc.hasNextInt()) {
                int valor = sc.nextInt();
                sc.nextLine();
                if (valor >= minimo && valor <= maximo) {
                    return valor;
                }
                System.out.println("Ingrese un número entre " + minimo + " y " + maximo + ".");
            } else {
                System.out.println("Debe ingresar un número entero.");
                sc.nextLine();
            }
        }
    }

    static double leerDecimal(Scanner sc, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            if (sc.hasNextDouble()) {
                double valor = sc.nextDouble();
                sc.nextLine();
                if (valor >= 0) {
                    return valor;
                }
                System.out.println("El peso no puede ser negativo.");
            } else {
                System.out.println("Debe ingresar un número (use punto para decimales, ej: 12.5).");
                sc.nextLine();
            }
        }
    }

    static String leerTexto(Scanner sc, String mensaje) {
        String texto;
        do {
            System.out.print(mensaje);
            texto = sc.nextLine().trim();
            if (texto.isEmpty()) {
                System.out.println("Este dato no puede quedar vacío.");
            }
        } while (texto.isEmpty());
        return texto;
    }

    static String leerCedula(Scanner sc) {
        String cedula;
        do {
            System.out.print("Cédula (10 dígitos): ");
            cedula = sc.nextLine().trim();
            if (!cedulaValida(cedula)) {
                System.out.println("La cédula debe tener exactamente 10 dígitos numéricos.");
            }
        } while (!cedulaValida(cedula));
        return cedula;
    }

    static boolean cedulaValida(String cedula) {
        if (cedula.length() != 10) {
            return false;
        }
        for (int i = 0; i < cedula.length(); i++) {
            if (!Character.isDigit(cedula.charAt(i))) {
                return false;
            }
        }
        return true;
    }
}