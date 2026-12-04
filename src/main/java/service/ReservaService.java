package service;

public class ReservaService {
    public ReservaService(Object repository) {

    }

    public String registrar(
            String habitacion,
            String cliente,
            java.time.LocalDate fecha) {

        if (habitacion == null || habitacion.isBlank() ||
                cliente == null || cliente.isBlank() ||
                fecha == null) {

            return "Debe ingresar los datos requeridos";
        }

        if (!habitacion.matches("[123][0-9]{2}")) {
            return "Ingrese una habitación valida";
        }

        return "";
    }
}
