package cl.llanquihuetour.data;

import cl.llanquihuetour.model.ExcursionCultural;
import cl.llanquihuetour.model.PaseoLacustre;
import cl.llanquihuetour.model.RutaGastronomica;

import java.util.ArrayList;
import java.util.List;

public class GestorServicios {
    private final List<RutaGastronomica> rutasGastronomicas = new ArrayList<>();
    private final List<PaseoLacustre> paseosLacustres = new ArrayList<>();
    private final List<ExcursionCultural> excursionesCulturales = new ArrayList<>();

    public void agregarRutasGastronomicas() {
        rutasGastronomicas.add(new RutaGastronomica("Borde Lago Llanquihue", 6, 3));
        rutasGastronomicas.add(new RutaGastronomica("Caleta Puerto Montt", 4, 1));
        rutasGastronomicas.add(new RutaGastronomica("Once Alemana en Ensenada", 3, 1));
    }

    public void agregarPaseosLacustres() {
        paseosLacustres.add(new PaseoLacustre("Peulla Full Day", 12, "Catamarán"));
        paseosLacustres.add(new PaseoLacustre("Rafting en Petrohue", 8, "Balsas"));
    }

    public void agregarExcursionesCulturales() {
        excursionesCulturales.add(new ExcursionCultural("Musica en el Llanquihue", 4, "Anfiteatro Frutillar"));
        excursionesCulturales.add(new ExcursionCultural("Experiencia Mapuche", 8, "Lafken Mapu Lahual"));
    }

    public List<RutaGastronomica> getListarRutasGastronomicas() {
        return new ArrayList<>(rutasGastronomicas);
    }

    public List<PaseoLacustre> getListarPaseosLacustres() {
        return new ArrayList<>(paseosLacustres);
    }

    public List<ExcursionCultural> getListarExcursionesCulturales() {
        return new ArrayList<>(excursionesCulturales);
    }

}
