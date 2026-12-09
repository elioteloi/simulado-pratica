package br.com.senai.reservas.dto;

public record ChamadoRequest(
        Long id,
        String titulo,
        String  descricao,
        String local,
        String prioridade
) {
}