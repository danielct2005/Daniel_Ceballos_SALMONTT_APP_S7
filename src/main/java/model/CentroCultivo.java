package model;

public class CentroCultivo extends UnidadOperativa {
    private String ubicacionGeografica;
    private int capacidadJaulas;

    public CentroCultivo(String nombre, int codigo, String ubicacionGeografica, int capacidadJaulas) {
        super(nombre, codigo);
        this.ubicacionGeografica = ubicacionGeografica;
        this.capacidadJaulas = capacidadJaulas;
    }

    // Sobrescribimos el método de la superclase (Paso 1)
    @Override
    public void mostrarInformacion() {
        System.out.println("--- Centro de Cultivo ---");
        System.out.println("Nombre: " + getNombre());
        System.out.println("Código: " + getCodigo());
        System.out.println("Ubicación: " + ubicacionGeografica);
        System.out.println("Capacidad de Jaulas: " + capacidadJaulas);
    }
}