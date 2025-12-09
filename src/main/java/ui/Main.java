package ui;

import data.GestorUnidades;

public class Main {

    public static void main(String[] args) {
        // Creamos una instancia del gestor de unidades
        GestorUnidades gestor = new GestorUnidades();

        // Llamamos al método que recorre y muestra la información polimórficamente
        gestor.listarUnidadesPolimorficamente();

        // Si prefieres usar la lista en el Main (alternativa al método anterior):
        // System.out.println("\n--- Recorrido Alternativo en Main ---");
        // for (UnidadOperativa unidad : gestor.getUnidades()) {
        //     unidad.mostrarInformacion();
        //     System.out.println("---");
        // }
    }
}