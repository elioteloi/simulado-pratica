package br.com.senai.reservas.dto;

import br.com.senai.reservas.domain.StatusReserva;

public record CancelamentoResponse(Long id, String responsavel, StatusReserva status) {}
