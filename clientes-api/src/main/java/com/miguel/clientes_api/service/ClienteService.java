package com.miguel.clientes_api.service;


import com.miguel.clientes_api.model.Cliente;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class ClienteService {

    private  ArrayList<Cliente> clientes = new ArrayList<>();
    private Long nextId = 1L;

    public ArrayList<Cliente> listar() {
        return this.clientes;
    }


    public Cliente criarCliente(Cliente c){
        c.setId(nextId);
        nextId++;
        clientes.add(c);
        return c;
    }

    public Cliente buscarPorId(Long id){
        if (clientes.isEmpty()){
            return null;
        }
        for(Cliente c : clientes){
            if(c.getId().equals(id)){
                return c;
            }
        }return null;
    }

    public boolean removerCliente( Long id){
       for(Cliente c:clientes){
           if(c.getId().equals(id)){
               clientes.remove(c);
               return true;
           }
       }
       return false;
    }

    public Cliente atualizar(Long id,Cliente novo){
        for(Cliente c:clientes){
           if(c.getId().equals(id)){
               c.setNome(novo.getNome());
               c.setEmail(novo.getEmail());
               c.setIdade(novo.getIdade());
               return novo;
           }
        }
        return null;
    }

}
