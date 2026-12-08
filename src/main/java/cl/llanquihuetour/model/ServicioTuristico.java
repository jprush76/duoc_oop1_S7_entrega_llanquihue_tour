package cl.llanquihuetour.model;

public class ServicioTuristico {
    private String nombre;
    private int duracionHoras;

    public ServicioTuristico(String nombre, int duracionHoras) {
        this.nombre = nombre;
        this.setDuracionHoras(duracionHoras);
    }

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public int getDuracionHoras() {
        return duracionHoras;
    }
    public void setDuracionHoras(int duracionHoras) {
        if (duracionHoras <= 0 ) {
            throw new IllegalArgumentException("El servicio turístico no puede durar 0 o menos horas.");
        } else {
            this.duracionHoras = duracionHoras;
        }
    }

    public String mostrarInformacion() {
        return "ServicioTuristico {" +
                "nombre='" + nombre + '\'' +
                ", duracionHoras=" + duracionHoras +
                '}';
    }

    @Override
    public String toString() {
        return "ServicioTuristico{" +
                "nombre='" + nombre + '\'' +
                ", duracionHoras=" + duracionHoras +
                '}';
    }
}
