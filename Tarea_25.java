import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.Scanner;

public class Tarea_25 {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("Introduce una dirección ip o indica 'salir' para terminar: ");
            String direccion = scanner.nextLine().trim();

            if (direccion.equalsIgnoreCase("salir")) {
                System.out.println("Saliendo del programa");
                break;
            }
            System.out.println("Elige una opción:");
            System.out.println("1. Comprobar puertos conocidos (21, 22, 80, 443)");
            System.out.println("2. Indicar un puerto específico");
            int opcion;
            try {
                opcion = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Opción inválida. Inténtalo de nuevo.");
                continue;
            }
            int[] puertos = {21, 22, 80, 443};
            switch (opcion) {
                case 1:
                    for (int puerto : puertos) {
                        analizarPuerto(direccion, puerto);
                    }
                    break;
                case 2:
                    System.out.print("Introduce el número de puerto: ");
                    try {
                        int puertoElegido = Integer.parseInt(scanner.nextLine());
                        analizarPuerto(direccion, puertoElegido);
                    } catch (NumberFormatException e) {
                        System.out.println("Puerto no válido.");
                    }
                    break;
                default:
                    System.out.println("Opción no válida.");
                    break;
            }
        }
        scanner.close();
    }

    public static void analizarPuerto(String host, int puerto) {
        try (Socket socket = new Socket()) {
            socket.connect(new InetSocketAddress(host, puerto), 1000);
            System.out.println(" Puerto " + puerto + " abierto en " + host);
        } catch (IOException e) {
            System.out.println(" Puerto " + puerto + " cerrado.");
        }
    }
}

