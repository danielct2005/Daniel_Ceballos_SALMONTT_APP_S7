package model;

// Clase base que representa cualquier unidad operativa de Salmontt
public abstract class UnidadOperativa {
    private String nombre;
    private int codigo;

    public UnidadOperativa(String nombre, int codigo) {
        this.nombre = nombre;
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public int getCodigo() {
        return codigo;
    }

    // Método abstracto que debe ser implementado por las subclases (Paso 1)
    public abstract void mostrarInformacion();
}