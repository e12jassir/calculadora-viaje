import java.util.Scanner;

public class CalculadoraViajeCli {

    private final CalculadoraViaje calculadora;
    private final Scanner scanner;

    public CalculadoraViajeCli() {
        this.calculadora = new CalculadoraViaje();
        this.scanner = new Scanner(System.in);
    }

    public void iniciar() {
        int opcion = 0;

        do {
            mostrarMenu();
            if (scanner.hasNextInt()) {
                opcion = scanner.nextInt();
                scanner.nextLine();
                procesarOpcion(opcion);
            } else {
                System.out.println("Entrada inválida. Por favor ingrese un número del 1 al 5.");
                scanner.nextLine();
            }
        } while (opcion != 5);

        scanner.close();
    }

    private void mostrarMenu() {
        System.out.println("\n=== Calculadora de Viaje ===");
        System.out.println("1. Calcular tiempo estimado de viaje");
        System.out.println("2. Calcular combustible necesario");
        System.out.println("3. Calcular costo del combustible");
        System.out.println("4. Calcular costo total del viaje");
        System.out.println("5. Salir");
        System.out.print("Seleccione una opción: ");
    }

    private void procesarOpcion(int opcion) {
        switch (opcion) {
            case 1:
                try {
                    double distancia = leerDouble("Ingrese la distancia del viaje en km: ");
                    double velocidad = leerDouble("Ingrese la velocidad promedio en km/h: ");
                    double horas = calculadora.calcularTiempoViaje(distancia, velocidad);
                    System.out.printf("Tiempo estimado de viaje: %.2f horas%n", horas);
                } catch (IllegalArgumentException e) {
                    System.out.println("Error: " + e.getMessage());
                }
                break;
            case 2:
                System.out.print("Ingrese la distancia del viaje en kilómetros: ");
                double distancia = scanner.nextDouble();
                System.out.print("Ingrese el consumo del vehículo en km por litro: ");
                double consumo = scanner.nextDouble();
                double litros = calculadora.calcularCombustibleNecesario(distancia, consumo);
                System.out.println("Combustible necesario: " + litros + " litros");
                break;
            case 3:
                try {
                    double litrosNecesarios = leerDouble("Ingrese los litros necesarios: ");
                    double precioPorLitro = leerDouble("Ingrese el precio por litro de combustible: ");
                    double costoCombustible = calculadora.calcularCostoCombustible(litrosNecesarios, precioPorLitro);
                    System.out.printf("Costo del combustible: $%.2f%n", costoCombustible);
                } catch (IllegalArgumentException e) {
                    System.out.println("Error: " + e.getMessage());
                }
                break;
            case 4:
             try {
                double costoCombustible = leerDouble("Ingrese el costo del combustible: ");
                double otrosGastos = leerDouble("Ingrese otros gastos del viaje: ");
                double costoTotal = calculadora.calcularCostoTotalViaje(costoCombustible, otrosGastos);
                System.out.printf("Costo total del viaje: $%.2f%n", costoTotal);
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
                break;
            case 5:
                System.out.println("Saliendo de Calculadora de Viaje...");
                break;
            default:
                System.out.println("Opción no válida. Seleccione entre 1 y 5.");
        }
    }

    private double leerDouble(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            if (scanner.hasNextDouble()) {
                double valor = scanner.nextDouble();
                scanner.nextLine();
                return valor;
            }
            System.out.println("Entrada inválida. Por favor ingrese un número válido.");
            scanner.nextLine();
        }
    }
}
