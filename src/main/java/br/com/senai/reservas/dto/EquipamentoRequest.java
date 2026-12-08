package br.com.senai.reservas.dto;

public record EquipamentoRequest(
        Long id,
        String nome,
        String patrimonio,
        Boolean ativo
) {}
