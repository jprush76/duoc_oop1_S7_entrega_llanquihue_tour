package cl.llanquihuetour.ui;


import cl.llanquihuetour.data.GestorServicios;

public class Main {
    public static void main(String[] args) {
        GestorServicios gs = new GestorServicios();

        try {
            // carga en memoria la lista
            gs.agregarRutasGastronomicas();
            gs.agregarPaseosLacustres();
            gs.agregarExcursionesCulturales();
            System.out.println("\n===== SERVICIOS TURISTICOS =====");
            for(var servicio : gs.getServiciosTuristicos()) {
                System.out.println(servicio.mostrarInformacion());
            }
        } catch (Exception e) {
            System.out.println("ERROR: No se pudieron cargar los servicios turísticos. " + e.getMessage());
        }
    }
}
