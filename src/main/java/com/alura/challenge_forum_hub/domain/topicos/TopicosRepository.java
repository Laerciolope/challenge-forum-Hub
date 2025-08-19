package com.alura.challenge_forum_hub.domain.topicos;


import com.alura.challenge_forum_hub.domain.usuario.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TopicosRepository extends JpaRepository<Topico, Long> {

    int countByAutor(Usuario enviados);

}