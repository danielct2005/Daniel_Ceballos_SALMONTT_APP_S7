package model;

public class PlantaProceso extends UnidadOperativa {
    private String tipoProceso; // Ejemplo: Fileteado, Congelado, Ahumado
    private double capacidadProcesamientoTon;

    public PlantaProceso(String nombre, int codigo, String tipoProceso, double capacidadProcesamientoTon) {
        super(nombre, codigo);
        this.tipoProceso = tipoProceso;
        this.capacidadProcesamientoTon = capacidadProcesamientoTon;
    }

    // Sobrescribimos el método de la superclase (Paso 1)
    @Override
    public void mostrarInformacion() {
        System.out.println("--- Planta de Proceso ---");
        System.out.println("Nombre: " + getNombre());
        System.out.println("Código: " + getCodigo());
        System.out.println("Tipo de Proceso: " + tipoProceso);
        System.out.println("Capacidad (Ton/Día): " + capacidadProcesamientoTon);
    }
}