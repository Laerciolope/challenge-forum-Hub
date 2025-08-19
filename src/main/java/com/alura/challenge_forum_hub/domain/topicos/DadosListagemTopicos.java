package com.alura.challenge_forum_hub.domain.topicos;

import com.alura.challenge_forum_hub.domain.respostas.StatusResposta;

import java.time.LocalDateTime;

public record DadosListagemTopicos(
        Long id,
        String autor,
        String titulo,
        String mensagem,
        LocalDateTime data,
        StatusResposta status
) {

    public DadosListagemTopicos(Topico topico) {

        this(   topico.getId(),
                topico.getAutor().getNome(),
                topico.getTitulo(),
                topico.getMensagem(),
                topico.getData(),
                topico.getStatus()
        );

    }
}