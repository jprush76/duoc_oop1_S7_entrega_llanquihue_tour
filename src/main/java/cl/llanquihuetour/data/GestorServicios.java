package cl.llanquihuetour.data;

import cl.llanquihuetour.model.ExcursionCultural;
import cl.llanquihuetour.model.PaseoLacustre;
import cl.llanquihuetour.model.RutaGastronomica;
import cl.llanquihuetour.model.ServicioTuristico;

import java.util.ArrayList;
import java.util.List;

public class GestorServicios {
    private final List<ServicioTuristico> serviciosTuristicos = new ArrayList<>();

    public void agregarRutasGastronomicas() {
        serviciosTuristicos.add(new RutaGastronomica("Borde Lago Llanquihue", 6, 3));
        serviciosTuristicos.add(new RutaGastronomica("Caleta Puerto Montt", 4, 1));
        serviciosTuristicos.add(new RutaGastronomica("Once Alemana en Ensenada", 3, 1));
    }

    public void agregarPaseosLacustres() {
        serviciosTuristicos.add(new PaseoLacustre("Peulla Full Day", 12, "Catamarán"));
        serviciosTuristicos.add(new PaseoLacustre("Rafting en Petrohue", 8, "Balsas"));
    }

    public void agregarExcursionesCulturales() {
        serviciosTuristicos.add(new ExcursionCultural("Musica en el Llanquihue", 4, "Anfiteatro Frutillar"));
        serviciosTuristicos.add(new ExcursionCultural("Experiencia Mapuche", 8, "Lafken Mapu Lahual"));
    }

    public List<ServicioTuristico> getServiciosTuristicos() {
        return new ArrayList<>(serviciosTuristicos);
    }


}
