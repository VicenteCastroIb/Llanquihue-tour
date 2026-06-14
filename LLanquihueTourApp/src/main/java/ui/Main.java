package ui;

import data.GestorDatos;
import model.ServicioTour;

/**
 * Clase principal de la aplicación.
 * Inicia el proceso de carga, visualización y filtrado de los tours.
 */
public class Main {
    public static void main(String[] args) throws Exception {
        // Objeto vacío que se usará como referencia inicial para crear GestorDatos
        ServicioTour tour = new ServicioTour();
        // Se crea el gestor de datos encargado de leer y manipular la lista de tours
        GestorDatos lista = new GestorDatos(tour);
        // Carga los tours desde el archivo tiposTour.txt
        lista.leerArchivo();
        // Muestra todos los tours cargados
        lista.mostrarTours();
        // Filtra y clasifica los tours según su duración
        lista.filtrarTours();
    }
}