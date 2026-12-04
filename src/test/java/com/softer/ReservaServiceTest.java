package com.softer;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class ReservaServiceTest {

    private ReservaRepository reservaRepository;
    private ReservaService reservaService;

    @BeforeEach
    void setUp() {
        reservaRepository = mock(ReservaRepository.class);
        reservaService = new ReservaService(reservaRepository);
    }

    @Test
    void shouldReturnRequiredFieldsErrorWhenFieldsAreBlank() {
        String resultado = reservaService.registrarReserva("", "Carlos Perez", LocalDate.now().plusDays(1));
        assertEquals("Debe ingresar los datos requeridos", resultado);
        verify(reservaRepository, never()).guardar(any());
    }
    @Test
    void shouldReturnInvalidRoomErrorWhenRoomNumberDoesNotMatchFormat() {
        String resultado = reservaService.registrarReserva("401", "Carlos Perez", LocalDate.now().plusDays(1));
        assertEquals("Ingrese una habitación valida", resultado);
        verify(reservaRepository, never()).guardar(any());
    }
    @Test
    void shouldReturnShortNameErrorWhenClientNameHasLessThanFourLetters() {
        String resultado = reservaService.registrarReserva("101", "Ana", LocalDate.now().plusDays(1));
        assertEquals("Recuerde que el nombre del cliente debe contener al menos cuatro caracteres", resultado);
        verify(reservaRepository, never()).guardar(any());
    }

    @Test
    void shouldReturnInvalidDateErrorWhenDateIsNotAfterToday() {
        String resultado = reservaService.registrarReserva("101", "Carlos Perez", LocalDate.now());
        assertEquals("Debe ingresar una fecha valida", resultado);
        verify(reservaRepository, never()).guardar(any());
    }

    @Test
    void shouldSaveReservationAndReturnSuccessWhenDataIsValid() {
        LocalDate fechaManana = LocalDate.now().plusDays(1);
        String resultado = reservaService.registrarReserva("205", "Carlos Perez", fechaManana);
        assertEquals("El registro ha sido exitoso", resultado);
        verify(reservaRepository, times(1)).guardar(any(ReservaHabitacion.class));
    }
}