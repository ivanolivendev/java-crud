package org.example.crud.controller;


import org.example.crud.model.Cliente;
import org.example.crud.service.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    @GetMapping
    public List<Cliente> listar()
    {return   clienteService.findAll(); }

    @PostMapping
    public void salvar(@RequestBody Cliente cliente)
    {
        clienteService.save(cliente);
    }

    @PutMapping("/{id}")
    public Cliente atualizar(@RequestBody Cliente cliente, @PathVariable Long id) {
        return clienteService.update(id,cliente);
    }

    @DeleteMapping("/{id}")
    public  void deleteById(@PathVariable Long id) {

        clienteService.deleteById(id);
    }

}
