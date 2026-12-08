package com.andrey.gerenciador_estoque.controller;

import java.util.List;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


import com.andrey.gerenciador_estoque.domain.Produto;
import com.andrey.gerenciador_estoque.service.ProdutoService;

import lombok.RequiredArgsConstructor;


@RestController
@RequestMapping("/produtos")
@RequiredArgsConstructor
public class ProdutoController {

    private final ProdutoService service;

    @GetMapping
    public List<Produto> listar() {
        return service.listarProdutos();
    }

    @PostMapping("/novo")
    public Produto cadastrar(@RequestBody Produto produto){
        return service.adicionarNovoProduto(produto);
    }

    @DeleteMapping("/deletar/{id}")
    public void excluir(@PathVariable Long id){
        service.deletarProdutoPeloID(id);
    }


}
