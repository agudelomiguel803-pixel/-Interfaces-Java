
public interface Alquilable {
    // Método abstracto
    double calcularPrecioAlquier(int dias);

    
    default void mostrarDetalles() {
        System.out.println("Procesando cotización de vehículo...");
    }
}