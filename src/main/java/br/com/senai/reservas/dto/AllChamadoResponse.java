package br.com.senai.reservas.dto;


public record AllChamadoResponse(
        Long id,
        String titulo,
        String  descricao,
        String local,
        String prioridade
) {
}
