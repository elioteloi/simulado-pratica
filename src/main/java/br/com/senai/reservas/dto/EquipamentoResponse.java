package br.com.senai.reservas.dto;

public record EquipamentoResponse(
        Long id,
        String nome,
        String patrimonio,
        Boolean ativo
) {
}
