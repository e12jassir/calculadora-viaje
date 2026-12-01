public class CalculadoraViaje {

    /**
     * Calcula el tiempo estimado de viaje en horas.
     */
    public double calcularTiempoViaje(double distanciaKm, double velocidadKmH) {
        if (distanciaKm < 0 || velocidadKmH <= 0) {
            throw new IllegalArgumentException("La distancia no puede ser negativa y la velocidad debe ser mayor a cero.");
        }
        return distanciaKm / velocidadKmH;
    }

// Dev 2 - feature/combustible-necesario:
    public double calcularCombustibleNecesario(double distanciaKm, double consumoKmPorLitro) {
        if (distanciaKm < 0 || consumoKmPorLitro <= 0) {
            throw new IllegalArgumentException("La distancia no puede ser negativa y el consumo debe ser mayor a cero.");
        }
        return distanciaKm / consumoKmPorLitro;
    }

    // TODO (Dev 3 - feature/costo-combustible):
    // Implementar calcularCostoCombustible(double litrosNecesarios, double precioPorLitro)

        // Dev 4 - feature/costo-total-viaje:
    public double calcularCostoTotalViaje(double costoCombustible, double otrosGastos) {
        if (costoCombustible < 0 || otrosGastos < 0) {
            throw new IllegalArgumentException("El costo del combustible y los otros gastos no pueden ser negativos.");
        }
        return costoCombustible + otrosGastos;
    }
}
