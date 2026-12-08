package cl.llanquihuetour.model;

public class PaseoLacustre extends ServicioTuristico{
    private String tipoEmbarcacion;

    public PaseoLacustre(String nombre, int duracionHoras, String tipoEmbarcacion) {
        super(nombre, duracionHoras);
        this.tipoEmbarcacion = tipoEmbarcacion;
    }
    public String getTipoEmbarcacion() {
        return tipoEmbarcacion;
    }
    public void setTipoEmbarcacion(String tipoEmbarcacion) {
        this.tipoEmbarcacion = tipoEmbarcacion;
    }

    @Override
    public String mostrarInformacion() {
        return "PaseoLacustre {" +
                "nombre=" + this.getNombre() +
                ", duracionHoras=" + this.getDuracionHoras() +
                ", tipoEmbarcacion='" + tipoEmbarcacion + '\'' +
                '}';
    }

    @Override
    public String toString() {
        return "PaseoLacustre{" +
                "nombre=" + this.getNombre() +
                ", duracionHoras=" + this.getDuracionHoras() +
                ", tipoEmbarcacion='" + tipoEmbarcacion + '\'' +
                '}';
    }
}
