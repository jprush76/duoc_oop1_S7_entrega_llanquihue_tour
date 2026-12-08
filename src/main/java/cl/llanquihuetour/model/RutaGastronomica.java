package cl.llanquihuetour.model;

public class RutaGastronomica extends ServicioTuristico{
    private int numeroDeParadas;

    public RutaGastronomica(String nombre, int duracionHoras, int numeroDeParadas) {
        super(nombre, duracionHoras);
        this.numeroDeParadas = numeroDeParadas;
    }

    public int getNumeroDeParadas() {
        return numeroDeParadas;
    }

    public void setNumeroDeParadas(int numeroDeParadas) {
        if (numeroDeParadas < 0 ) {
            throw new IllegalArgumentException("Esta ruta gastronómica no puede tener menos de 0 paradas.");
        } else {
            this.numeroDeParadas = numeroDeParadas;
        }
    }

    @Override
    public String mostrarInformacion() {
        return "RutaGastronomica {" +
                "nombre=" + this.getNombre() +
                ", duracionHoras=" + this.getDuracionHoras() +
                ", numeroDeParadas=" + numeroDeParadas +
                '}';
    }

    @Override
    public String toString() {
        return "RutaGastronomica{" +
                "nombre=" + this.getNombre() +
                ", duracionHoras=" + this.getDuracionHoras() +
                ", numeroDeParadas=" + numeroDeParadas +
                '}';
    }
}
