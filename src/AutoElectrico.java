public class AutoElectrico implements Alquilable, Cargable {
    private String modelo;
    private double precioBasePorDia;

    public AutoElectrico(String modelo, double precioBasePorDia) {
        this.modelo = modelo;
        this.precioBasePorDia = precioBasePorDia;
    }

    @Override
    public double calcularPrecioAlquier(int dias) {
        // Cálculo del costo total incluyendo el mantenimiento
        double totalAlquiler = (precioBasePorDia * dias) + 20.00;
        return totalAlquiler;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("Detalles del vehículo: " + modelo);
        System.out.println("Valor diario: $" + precioBasePorDia);
        System.out.println("Cargo adicional por batería: $20.00");
    }

    @Override
    public void cargarBateria() {
        System.out.println("Conectando el modelo " + modelo + " al puerto de carga rápida...");
        System.out.println("Proceso de carga activado.");
    }
}