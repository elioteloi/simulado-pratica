package br.com.senai.reservas.dto;

public record SalaResponse(
        Long id, String nome, String localizacao, Integer capacidade, Boolean ativa) {}
