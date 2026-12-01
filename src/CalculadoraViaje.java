public class CalculadoraViaje {

    // TODO (Dev 1 - feature/tiempo-viaje):
    // Implementar calcularTiempoViaje(double distanciaKm, double velocidadKmH)

// Dev 2 - feature/combustible-necesario:
    public double calcularCombustibleNecesario(double distanciaKm, double consumoKmPorLitro) {
        if (distanciaKm < 0 || consumoKmPorLitro <= 0) {
            throw new IllegalArgumentException("La distancia no puede ser negativa y el consumo debe ser mayor a cero.");
        }
        return distanciaKm / consumoKmPorLitro;
    }

    // TODO (Dev 3 - feature/costo-combustible):
    // Implementar calcularCostoCombustible(double litrosNecesarios, double precioPorLitro)

    // TODO (Dev 4 - feature/costo-total-viaje):
    // Implementar calcularCostoTotalViaje(double costoCombustible, double otrosGastos)
}
