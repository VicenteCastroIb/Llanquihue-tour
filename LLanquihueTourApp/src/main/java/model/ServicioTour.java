package model;

/**
 * Representa un servicio de tour ofrecido por la agencia Llanquihue Tour.
 * Contiene la información básica del tour: nombre, tipo, zona, duración y precio.
 */

public class ServicioTour {
    private String nombreTour;
    private String tipoTour;
    private String zonaTour;
    private String duracionTour;
    private String precioTour;

    public ServicioTour() {
    }

    public String getNombreTour() {
        return nombreTour;
    }

    public void setNombreTour(String nombreTour) {
        this.nombreTour = nombreTour;
    }

    public String getTipoTour() {
        return tipoTour;
    }

    public void setTipoTour(String tipoTour) {
        this.tipoTour = tipoTour;
    }

    public String getZonaTour() {
        return zonaTour;
    }

    public void setZonaTour(String zonaTour) {
        this.zonaTour = zonaTour;
    }

    public String getDuracionTour() {
        return duracionTour;
    }

    public void setDuracionTour(String duracionTour) {
        this.duracionTour = duracionTour;
    }

    public String getPrecioTour() {
        return precioTour;
    }

    public void setPrecioTour(String precioTour) {
        this.precioTour = precioTour;
    }

    /**
     * Representación en texto del tour, con todos sus atributos.
     */

    @Override
    public String toString() {
        return "nombre tour='" + nombreTour + '\'' +
                ", tipo='" + tipoTour + '\'' +
                ", zona='" + zonaTour + '\'' +
                ", duracion='" + duracionTour + '\'' +
                ", precio='" + precioTour + '\'' +
                '}';
    }
}
