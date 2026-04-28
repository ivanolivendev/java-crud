package org.example.crud.service;

import org.example.crud.model.Cliente;
import org.example.crud.repository.ClienteRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepositorio clienteRepositorio;

    public List<Cliente> findAll() {
        return clienteRepositorio.findAll();
    }

    public Cliente findById(Long id) {
        return clienteRepositorio.findById(id).orElse(null);
    }

    public void save (Cliente cliente){
         clienteRepositorio.save(cliente);
    }

    public Cliente update(Long id, Cliente clienteAtualizado) {
        // 1. Tenta buscar o cliente no banco
        Optional<Cliente> caixa = clienteRepositorio.findById(id);

        // 2. Verifica se o cliente realmente existe (se a caixa não está vazia)
        if (caixa.isPresent()) {
            // 3. Pega o cliente que está lá dentro
            Cliente clienteExistente = caixa.get();

            // 4. Atualiza os campos
            clienteExistente.setNome(clienteAtualizado.getNome());
            // Se tiver outros campos, atualize aqui...

            // 5. Salva e retorna o cliente atualizado
            return clienteRepositorio.save(clienteExistente);
        }

        // 6. Se não existir, retorna null (ou você pode lançar um erro)
        return null;
    }

    public void deleteById(Long id) {
        // É uma boa prática verificar se existe antes de deletar
        if (clienteRepositorio.existsById(id)) {
            clienteRepositorio.deleteById(id);
        }
    }
}
