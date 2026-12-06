package br.com.senai.reservas.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record SalaRequest(
        @NotBlank String nome,
        @NotBlank String localizacao,
        @NotNull @Positive Integer capacidade,
        @NotNull Boolean ativa) {}
