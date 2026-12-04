package service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ReservaServiceTest {

    @Test
    void test1_CamposVacios() {
        ReservaService service = new ReservaService(null);
        String resultado = service.registrar("", "", null);
        assertEquals("Debe ingresar los datos requeridos", resultado);
    }

    @Test
    void test2_HabitacionInvalida() {
        ReservaService service = new ReservaService(null);
        String resultado = service.registrar("400", "Carlos", java.time.LocalDate.now().plusDays(2));
        assertEquals("Ingrese una habitación valida", resultado);
    }
}
