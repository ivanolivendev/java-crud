package org.example.crud.service;

import org.example.crud.model.Categoria;
import org.example.crud.model.Produto;
import org.example.crud.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {

    @Autowired
    private ProdutoRepository produtoRepository;

    @Autowired
    private CategoriaService categoriaService; // Usamos o seu Service de categoria!

    public List<Produto> buscarTodos() {
        return produtoRepository.findAll();
    }

    public Produto buscarPorId(Long id) {
        return produtoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));
    }

    public Produto save(Produto produto) {
        // Validação: Se o produto veio com uma categoria, verificamos se ela existe
        if (produto.getCategoria() != null && produto.getCategoria().getId() != 0) {
            // Isso garante que não salvaremos um produto com uma categoria fantasma
            Categoria categoria = categoriaService.buscarPorId(produto.getCategoria().getId());
            produto.setCategoria(categoria);
        }
        return produtoRepository.save(produto);
    }

    public Produto update(Long id, Produto produto) {
        // Primeiro verificamos se o produto existe no banco
        buscarPorId(id);

        produto.setCodigo(id);
        return produtoRepository.save(produto);
    }

    public void delete(Long id) {
        // Verificamos se existe antes de tentar deletar
        Produto produto = buscarPorId(id);
        produtoRepository.delete(produto);
    }
}