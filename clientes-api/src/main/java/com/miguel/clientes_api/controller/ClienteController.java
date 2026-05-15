package com.miguel.clientes_api.controller;


import com.miguel.clientes_api.model.Cliente;
import com.miguel.clientes_api.service.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    @Autowired
    private  ClienteService clienteService;

    @GetMapping()
    public ResponseEntity<List<Cliente>> listarClientes(){
        return ResponseEntity.ok(clienteService.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cliente> buscarClientesPorId(@PathVariable Long id){
        return ResponseEntity.ok(clienteService.buscarPorId(id));
    }

    @PostMapping()
    public ResponseEntity<Cliente> cadastrarCliente(@RequestBody Cliente cliente){
        Cliente novo = clienteService.criarCliente(cliente);
        URI uri  =  URI.create("/produtos/"+novo.getId());

        // retorna status de sucesso 201 (created)
        return ResponseEntity.created(uri).body(novo);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Cliente> deletarCliente(@PathVariable Long id){

        return clienteService.removerCliente(id) ?  ResponseEntity.noContent().build():
                ResponseEntity.notFound().build();

    }


    @PutMapping("/{id}")
    public ResponseEntity<Cliente> atualizarCliente(@PathVariable Long id ,@RequestBody Cliente cliente){

        Cliente atualizar = clienteService.atualizar(id,cliente);
        if (atualizar == null) {
            return ResponseEntity.notFound().build();
        }
        URI uri  =  URI.create("/produtos/"+atualizar.getId());

        return ResponseEntity.created(uri).body(atualizar);
    }
}
