// Moto.java
public class Moto implements Alquilable {
    private String tipoMotor;
    private double tarifaDiaria;

    public Moto(String tipoMotor, double tarifaDiaria) {
        this.tipoMotor = tipoMotor;
        this.tarifaDiaria = tarifaDiaria;
    }

    @Override
    public double calcularPrecioAlquier(int dias) {
        double subtotal = tarifaDiaria * dias;
        if (dias > 5) {
            return subtotal - (subtotal * 0.10);
        }
        
        return subtotal;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("--- Información de la Motocicleta ---");
        System.out.println("Motor: " + tipoMotor);
        System.out.println("Costo diario de alquiler: $" + tarifaDiaria);
        System.out.println("-------------------------------------");
    }
}