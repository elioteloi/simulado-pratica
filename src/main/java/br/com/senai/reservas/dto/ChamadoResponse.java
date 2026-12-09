package br.com.senai.reservas.dto;

public record ChamadoResponse(
        String titulo,
        String  descricao,
        String local,
        String prioridade
) {
}
