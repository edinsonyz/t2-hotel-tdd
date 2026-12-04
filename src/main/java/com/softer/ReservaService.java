package com.softer;

import java.time.LocalDate;

public class ReservaService {
    private static final String REGEX_HABITACION = "[1-3][0-9]{2}";
    private static final int MIN_LETRAS_NOMBRE = 4;

    private final ReservaRepository reservaRepository;

    public ReservaService(ReservaRepository reservaRepository) {
        this.reservaRepository = reservaRepository;
    }

    public String registrarReserva(String numeroHabitacion, String nombreCliente, LocalDate fechaReserva) {
        if (faltanDatosRequeridos(numeroHabitacion, nombreCliente, fechaReserva)) {
            return "Debe ingresar los datos requeridos";
        }
        if (!esHabitacionValida(numeroHabitacion)) {
            return "Ingrese una habitación valida";
        }
        if (!esNombreValido(nombreCliente)) {
            return "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres";
        }
        if (!esFechaValida(fechaReserva)) {
            return "Debe ingresar una fecha valida";
        }

        reservaRepository.guardar(new ReservaHabitacion(numeroHabitacion, nombreCliente, fechaReserva));
        return "El registro ha sido exitoso";
    }

    private boolean faltanDatosRequeridos(String numeroHabitacion, String nombreCliente, LocalDate fechaReserva) {
        return numeroHabitacion == null || numeroHabitacion.isBlank()
                || nombreCliente == null || nombreCliente.isBlank()
                || fechaReserva == null;
    }

    private boolean esHabitacionValida(String numeroHabitacion) {
        return numeroHabitacion.matches(REGEX_HABITACION);
    }

    private boolean esNombreValido(String nombreCliente) {
        long letras = nombreCliente.chars().filter(Character::isLetter).count();
        return letras >= MIN_LETRAS_NOMBRE;
    }

    private boolean esFechaValida(LocalDate fechaReserva) {
        return fechaReserva.isAfter(LocalDate.now());
    }
}