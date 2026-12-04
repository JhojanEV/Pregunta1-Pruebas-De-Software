package service;

import model.Reserva;
import repository.ReservaRepository;

import java.time.LocalDate;

public class ReservaService {

    private final ReservaRepository repository;

    public ReservaService(ReservaRepository repository) {
        this.repository = repository;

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

        String nombre = cliente.trim();

        if (!nombre.matches("\\p{L}+(?:\\s+\\p{L}+)*") ||
                nombre.replace(" ", "").length() < 4) {

            return "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres";
        }

        if (!fecha.isAfter(java.time.LocalDate.now())) {
            return "Debe ingresar una fecha valida";
        }

        Reserva reserva = new Reserva(
                habitacion,
                nombre,
                fecha
        );

        repository.guardar(reserva);

        return "El registro ha sido exitoso";
    }
}
