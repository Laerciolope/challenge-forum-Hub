package com.alura.challenge_forum_hub.domain.usuario;

import jakarta.validation.constraints.NotBlank;

public record DadosAtualizarSenha(@NotBlank String novaSenha) {
}