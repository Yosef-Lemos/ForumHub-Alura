package com.forumhub.service;

import com.forumhub.dto.DadosCadastroTopico;
import com.forumhub.model.Topico;
import com.forumhub.repository.TopicoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TopicoService {

    @Autowired
    private TopicoRepository repository;

    public Topico criar(DadosCadastroTopico dados) {

        Topico topico = new Topico(
                dados.titulo(),
                dados.mensagem(),
                dados.autor(),
                dados.curso()
        );

        return repository.save(topico);
    }

    public List<Topico> listar(){
        return repository.findAll();
    }

}
