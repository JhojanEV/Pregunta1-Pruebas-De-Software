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
}
