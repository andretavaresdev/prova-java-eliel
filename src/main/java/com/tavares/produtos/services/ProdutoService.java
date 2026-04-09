package com.tavares.produtos.services;

import com.tavares.produtos.models.Produto;
import com.tavares.produtos.repositories.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProdutoService {
    @Autowired
    private ProdutoRepository repository;

    public Produto salvar(Produto produto){
        return repository.save(produto);
    }

    public List<Produto> listarTodos(){
        return repository.findAll();
    }

    public Optional<Produto> buscarPorId(Long id){
        return repository.findById(id);
    }

    public Optional<Produto> atualizar(Long id, Produto produtoAtualizado){
        return repository.findById(id)
                .map(produtoExistente -> {
                    produtoExistente.setNomeProduto(produtoAtualizado.getNomeProduto());
                    produtoExistente.setDescProduto(produtoAtualizado.getDescProduto());
                    produtoExistente.setPrecoUn(produtoAtualizado.getPrecoUn());
                    produtoExistente.setStatusProduto(produtoAtualizado.getStatusProduto());
                    return repository.save(produtoExistente);
                });
    }

    public void deletar(Long id){
        repository.deleteById(id);
    }
}
