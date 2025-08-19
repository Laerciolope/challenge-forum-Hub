package com.alura.challenge_forum_hub.domain.topicos;

import com.alura.challenge_forum_hub.domain.curso.DadosCurso;
import com.alura.challenge_forum_hub.domain.respostas.StatusResposta;

import java.time.LocalDateTime;

public record DadosDetalhamentoTopicos(
        Long id,
        String autor,
        String titulo,
        String mensagem,
        DadosCurso curso,
        LocalDateTime data,
        StatusResposta status
) {

    public DadosDetalhamentoTopicos(Topico topico) {

        this(   topico.getId(),
                topico.getAutor().getNome(),
                topico.getTitulo(),
                topico.getMensagem(),
                new DadosCurso(topico.getCurso()),
                topico.getData(),
                topico.getStatus()
        );

    }
}