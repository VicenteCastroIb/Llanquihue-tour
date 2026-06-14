package data;

import model.ServicioTour;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;

/**
 * Clase encargada de gestionar los datos de los tours:
 * lee el archivo de texto, crea los objetos ServicioTour,
 * los almacena en una lista y permite mostrarlos y filtrarlos.
 */

public class GestorDatos {
    private ServicioTour tour;
    private ArrayList<ServicioTour> listaTours; // Lista que almacena todos los tours leídos desde el archivo
    File archivo = new File("src/main/resources/tiposTour.txt"); // Archivo de texto con los datos de los tours, separados por ";"

    public GestorDatos(ServicioTour tour){
        this.tour = tour;
        listaTours = new ArrayList<>();
    }

    /**
     * Lee el archivo tiposTour.txt línea por línea.
     * Cada línea se separa por ";" y se usa para crear un objeto ServicioTour,
     * que luego se agrega a la lista listaTours.
     */

    public void leerArchivo(){
        try(BufferedReader br = new BufferedReader(new FileReader(archivo))){
            String linea;
            while((linea = br.readLine()) != null){
                ServicioTour tour = new ServicioTour();
                String[] datos = linea.split(";");
                tour.setNombreTour(datos[0]);
                tour.setTipoTour(datos[1]);
                tour.setZonaTour(datos[2]);
                tour.setDuracionTour(datos[3]);
                tour.setPrecioTour(datos[4]);
                listaTours.add(tour);
            }
        } catch (Exception e) {
            System.out.println("error: " + e.getMessage());
        }
    }

    /**
     * Recorre la lista de tours y muestra cada uno por consola.
     */

    public void mostrarTours() {
        for(ServicioTour tour : listaTours){
            System.out.println(tour);
        }
    }

    /**
     * Recorre la lista de tours y los clasifica según su duración:
     * - Corto: 1 a 2 horas.
     * - Duración media: 3 a 6 horas.
     * - Largo: más de 6 horas.
     */

    public void filtrarTours() {
        for(ServicioTour tour : listaTours){
            if(Integer.parseInt(tour.getDuracionTour()) <=2 && Integer.parseInt(tour.getDuracionTour()) > 0){
                System.out.println(tour.getNombreTour() + " es un tour corto.");
            } else if(Integer.parseInt(tour.getDuracionTour()) > 2 && Integer.parseInt(tour.getDuracionTour()) <= 6){
                System.out.println(tour.getNombreTour() + " es un tour de duracion media.");
            } else if (Integer.parseInt(tour.getDuracionTour()) > 6) {
                System.out.println(tour.getNombreTour() + " es un tour largo.");

            }
        }
    }
}
