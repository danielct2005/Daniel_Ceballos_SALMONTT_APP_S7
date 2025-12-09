package data;

import model.UnidadOperativa;
import model.CentroCultivo;
import model.PlantaProceso;
import java.util.ArrayList;
import java.util.List;

public class GestorUnidades {
    // Declaración de la colección polimórfica (Paso 2)
    private List<UnidadOperativa> unidades;

    public GestorUnidades() {
        // Inicializamos el ArrayList
        this.unidades = new ArrayList<>();
        cargarUnidadesIniciales();
    }

    // Método para cargar al menos 5 objetos combinando los tipos (Paso 2)
    private void cargarUnidadesIniciales() {
        unidades.add(new CentroCultivo("CC-Oceano Norte", 101, "Región de Los Lagos", 120));
        unidades.add(new PlantaProceso("PP-Puerto Montt", 201, "Fileteado y Envasado", 50.5));
        unidades.add(new CentroCultivo("CC-Humedales Sur", 102, "Región de Aysén", 80));
        unidades.add(new PlantaProceso("PP-Valparaíso", 202, "Congelado y Ahumado", 35.0));
        unidades.add(new CentroCultivo("CC-Islas Vírgenes", 103, "Región de Magallanes", 150));
        // Cumple con el mínimo de cinco objetos
    }

    // Método para recorrer la colección y mostrar la información (Paso 3)
    public void listarUnidadesPolimorficamente() {
        System.out.println("\n==============================================");
        System.out.println("         LISTADO DE UNIDADES OPERATIVAS         ");
        System.out.println("==============================================");

        // Recorrido polimórfico (Paso 3)
        for (UnidadOperativa unidad : unidades) {
            // La llamada invoca a la implementación de la subclase
            // aunque la referencia es de tipo UnidadOperativa.
            unidad.mostrarInformacion();
            System.out.println("----------------------------------------------");
        }
        System.out.println("Listado finalizado. Total de unidades: " + unidades.size());
    }

    // Retorna la lista (opcional, para usar en Main)
    public List<UnidadOperativa> getUnidades() {
        return unidades;
    }
}