package org.example.crud.controller;

import org.example.crud.model.Categoria;
import org.example.crud.service.CategoriaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categorias")
public class CategoriaController {

    @Autowired
    private CategoriaService categoriaService;

    // Listar todas as categorias
    @GetMapping
    public List<Categoria> findAll() {
        return categoriaService.findAll();
    }

    // Buscar uma categoria por ID
    @GetMapping("/{id}")
    public Categoria findById(@PathVariable Long id) {
        return categoriaService.buscarPorId(id);
    }

    // Criar nova categoria
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Categoria save(@RequestBody Categoria categoria) {
        return categoriaService.save(categoria);
    }

    // Atualizar categoria existente
    @PutMapping("/{id}")
    public Categoria update(@PathVariable Long id, @RequestBody Categoria categoria) {
        categoria.setId(id);
        return categoriaService.save(categoria);
    }

    // Deletar categoria
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        categoriaService.delete(id);
    }
}