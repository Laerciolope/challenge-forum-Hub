package com.alura.challenge_forum_hub.domain.respostas;

import com.alura.challenge_forum_hub.domain.usuario.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RespostaRepository extends JpaRepository<Resposta, Long> {

    List<Resposta> findAllByTopicoId(Long topicoId);

    int countByAutor(Usuario autor);

}