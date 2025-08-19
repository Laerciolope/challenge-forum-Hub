package com.alura.challenge_forum_hub.domain.respostas;


import jakarta.validation.constraints.NotBlank;

public record DadosAtualizarResposta(@NotBlank String mensagem) {
}