package br.com.senai.reservas.dto;

public record CategoriaRequest(
        Long id,
        String titulo,
        String  descricao,
        String local,
        String prioridade
) {
}