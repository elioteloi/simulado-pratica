package br.com.senai.reservas.dto;

public record CategoriaResponse(
        String titulo,
        String  descricao,
        String local,
        String prioridade
) {
}
