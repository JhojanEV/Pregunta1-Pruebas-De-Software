package service;

import org.junit.jupiter.api.Test;
import repository.ReservaRepository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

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

    @Test
    void test3_NombreInvalido() {
        ReservaService service = new ReservaService(null);
        String resultado = service.registrar("123", "Ana", java.time.LocalDate.now().plusDays(2));
        assertEquals("Recuerde que el nombre del cliente debe contener al menos cuatro caracteres", resultado);
    }

    @Test
    void test4_FechaInvalida() {
        ReservaService service = new ReservaService(null);
        String resultado = service.registrar("123", "Carlos", java.time.LocalDate.now().minusDays(1));
        assertEquals("Debe ingresar una fecha valida", resultado);
    }

    @Test
    void test5_RegistroExitoso() {
        ReservaRepository repository = mock(ReservaRepository.class);
        ReservaService service = new ReservaService(repository);
        String resultado = service.registrar("123", "Carlos", java.time.LocalDate.now().plusDays(5));
        assertEquals("El registro ha sido exitoso", resultado);
        verify(repository, times(1)).guardar(any());
    }

}
