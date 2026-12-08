package cl.llanquihuetour.ui;


import cl.llanquihuetour.data.GestorServicios;

public class Main {
    public static void main(String[] args) {
        GestorServicios gs = new GestorServicios();

        try {
            // carga en memoria la lista
            gs.agregarRutasGastronomicas();
            System.out.println("\n===== RUTAS GASTRONÓMICAS =====");
            for(var ruta : gs.getListarRutasGastronomicas()) {
                System.out.println(ruta);
            }
        } catch (Exception e) {
            System.out.println("ERROR: No se pudieron cargar las rutas gastronómicas. " + e.getMessage());
        }

        try {
            // carga en memoria la lista
            gs.agregarPaseosLacustres();
            System.out.println("\n===== PASEOS LACUSTRES =====");
            for(var paseo : gs.getListarPaseosLacustres()) {
                System.out.println(paseo);
            }
        } catch (Exception e) {
            System.out.println("ERROR: No se pudieron cargar los paseos lacustres. " + e.getMessage());
        }

        try {
            // carga en memoria la lista
            gs.agregarExcursionesCulturales();
            System.out.println("\n===== EXCURSIONES CULTURALES =====");
            for(var excursion : gs.getListarExcursionesCulturales()) {
                System.out.println(excursion);
            }
        } catch (Exception e) {
            System.out.println("ERROR: No se pudieron cargar las excursiones culturales. " + e.getMessage());
        }
    }
}
