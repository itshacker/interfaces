import java.util.ArrayList;
import java.util.Scanner;

public class GestorSmartCity {
    private static ArrayList<DispositivoIoT> redDispositivos = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            mostrarMenu();
            int opcion = Integer.parseInt(sc.nextLine());

            switch (opcion) {
                case 1:
                    añadirDispositivo();
                    break;
                case 2:
                    mostrarEstadoRed();
                    break;
                case 3:
                    lanzarMantenimientoGlobal();
                    break;
                case 4:
                    reinicioRemotoEmergencia();
                    break;
                case 5:
                    System.out.println("Saliendo del sistema de Smart City...");
                    return;
                default:
                    System.out.println("Opción no válida.");
            }
            System.out.println();
        }
    }

    private static void mostrarMenu() {
        System.out.println("=== GESTOR SMART CITY ===");
        System.out.println("1. Añadir nuevo dispositivo");
        System.out.println("2. Mostrar estado de la red");
        System.out.println("3. Lanzar mantenimiento global");
        System.out.println("4. Reinicio remoto de emergencia");
        System.out.println("5. Salir");
        System.out.print("Elige opción: ");
    }

    private static void añadirDispositivo() {
        System.out.println("¿Qué tipo de dispositivo desea añadir?");
        System.out.println("1. SemaforoInteligente  2. SensorContaminacion  3. PanelInformativo");
        int tipo = Integer.parseInt(sc.nextLine());

        System.out.print("ID: ");
        String id = sc.nextLine();
        System.out.print("Ubicación: ");
        String ubicacion = sc.nextLine();

        switch (tipo) {
            case 1:
                System.out.print("Estado inicial (Verde, Ámbar, Rojo): ");
                String estado = sc.nextLine();
                redDispositivos.add(new SemaforoInteligente(id, ubicacion, estado));
                System.out.println("Semaforo añadido.");
                break;
            case 2:
                System.out.print("Nivel CO2 (ppm): ");
                double nivelCO2 = Double.parseDouble(sc.nextLine());
                redDispositivos.add(new SensorContaminacion(id, ubicacion, nivelCO2));
                System.out.println("Sensor de contaminación añadido.");
                break;
            case 3:
                System.out.print("Texto mostrado: ");
                String texto = sc.nextLine();
                redDispositivos.add(new PanelInformativo(id, ubicacion, texto));
                System.out.println("Panel informativo añadido.");
                break;
            default:
                System.out.println("Tipo de dispositivo no válido.");
        }
    }

    private static void mostrarEstadoRed() {
        if (redDispositivos.isEmpty()) {
            System.out.println("No hay dispositivos en la red.");
            return;
        }
        System.out.println("=== ESTADO DE LA RED (Polimorfismo) ===");
        for (DispositivoIoT d : redDispositivos) {
            d.procesarDatos();
        }
    }

    private static void lanzarMantenimientoGlobal() {
        double costeTotal = 0.0;
        System.out.println("=== MANTENIMIENTO GLOBAL ===");
        for (DispositivoIoT d : redDispositivos) {
            if (d instanceof Mantenible) {
                Mantenible m = (Mantenible) d;
                m.realizarMantenimiento();
                costeTotal += m.calcularCosteMantenimiento();
            }
        }
        System.out.printf("Factura total del ayuntamiento por mantenimiento: %.2f €\n", costeTotal);
    }

    private static void reinicioRemotoEmergencia() {
        System.out.println("=== REINICIO REMOTO DE EMERGENCIA ===");
        int reinicios = 0;
        for (DispositivoIoT d : redDispositivos) {
            if (d instanceof ControlableRemotamente) {
                ControlableRemotamente c = (ControlableRemotamente) d;
                c.conectarWifi();
                c.reiniciarDispositivo();
                reinicios++;
            }
        }
        System.out.printf("Dispositivos reiniciados remotamente: %d\n", reinicios);
    }
}
