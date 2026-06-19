public class App {
    public static void main(String[] args) {
        
        Alquilable[] inventario = {
            new Auto("Toyota Corolla", 50.0),
            new Moto("Yamaha 300cc", 30.0),
            new AutoElectrico("Tesla Model 3", 80.0) 
        };

        System.out.println("===== LISTADO Y PRESUPUESTO DE VEHÍCULOS =====");
        for (Alquilable vehiculo : inventario) {
            vehiculo.mostrarDetalles();
            
            int diasDeAlquiler = 7;
            double precioFinal = vehiculo.calcularPrecioAlquier(diasDeAlquiler);
            
            System.out.println("Costo proyectado por " + diasDeAlquiler + " días: $" + precioFinal);
            System.out.println("**********************************************");
        }

        System.out.println("\n>> PROCESO DE MANTENIMIENTO ELÉCTRICO <<");
        
        // Accedemos al tercer elemento del inventario
        Alquilable vehiculoSeleccionado = inventario[2]; 

        if (vehiculoSeleccionado instanceof Cargable) {
            ((Cargable) vehiculoSeleccionado).cargarBateria();
        } else {
            System.out.println("El vehículo seleccionado no requiere carga eléctrica.");
        }
    }
}