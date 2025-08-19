package com.alura.challenge_forum_hub.domain.topicos;

import com.alura.challenge_forum_hub.domain.curso.Curso;

public record DadosAtualizarTopicos(
        String titulo,
        String mensagem,
        String curso
) {
}