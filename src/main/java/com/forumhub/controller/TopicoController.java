package com.forumhub.controller;

import com.forumhub.dto.DadosCadastroTopico;
import com.forumhub.model.Topico;
import com.forumhub.service.TopicoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    @Autowired
    private TopicoService service;

    @PostMapping
    public Topico criar(@RequestBody DadosCadastroTopico dados){
        return service.criar(dados);
    }

    @GetMapping
    public List<Topico> listar(){
        return service.listar();
    }
}
