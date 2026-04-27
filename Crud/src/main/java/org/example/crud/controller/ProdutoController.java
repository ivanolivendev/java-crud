package org.example.crud.controller;


import org.example.crud.model.Produto;
import org.example.crud.service.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    @Autowired
    private ProdutoService produtoService;

    @GetMapping
    public List<Produto> findAll() {
     return produtoService.buscarTodos();
    }

    @GetMapping("/{id}")
    public Produto findById(@PathVariable Long id) {
     return  produtoService.buscarPorId(id);
    }

    @PostMapping
    public Produto save(@RequestBody Produto produto) {
       return produtoService.save(produto);
    }

    @PutMapping("/{id}")
    public Produto update(@RequestBody Produto produto, @PathVariable Long id) {
        return produtoService.update(id,produto);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        produtoService.delete(id);
    }
}
