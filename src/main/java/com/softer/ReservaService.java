package com.softer;

import java.time.LocalDate;

public class ReservaService {
    private final ReservaRepository reservaRepository;

    public ReservaService(ReservaRepository reservaRepository) {
        this.reservaRepository = reservaRepository;
    }

    public String registrarReserva(String numeroHabitacion, String nombreCliente, LocalDate fechaReserva) {
        // Fase RED del Test 1: pendiente implementar validaciones
        return "";
    }
}