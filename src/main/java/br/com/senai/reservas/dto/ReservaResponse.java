package br.com.senai.reservas.dto;

import br.com.senai.reservas.domain.StatusReserva;
import java.time.LocalDateTime;

public record ReservaResponse(
        Long id,
        String responsavel,
        String emailResponsavel,
        Integer quantidadeParticipantes,
        LocalDateTime dataHoraInicio,
        LocalDateTime dataHoraFim,
        String finalidade,
        StatusReserva status,
        SalaResumoResponse sala) {}
