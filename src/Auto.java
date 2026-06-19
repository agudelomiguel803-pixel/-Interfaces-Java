public class Auto implements Alquilable {
    private String modelo;
    private double precioBasePorDia;

    public Auto(String modelo, double precioBasePorDia) {
        this.modelo = modelo;
        this.precioBasePorDia = precioBasePorDia;
    }

    @Override
    public double calcularPrecioAlquier(int dias) {
        double costoTotal = precioBasePorDia * dias;
        return costoTotal;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("--- Ficha Técnica del Automóvil ---");
        System.out.println("Modelo registrado: " + modelo);
        System.out.println("Tarifa diaria establecida: $" + precioBasePorDia);
    }
}