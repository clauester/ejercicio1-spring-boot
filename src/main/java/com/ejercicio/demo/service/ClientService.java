package com.ejercicio.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ejercicio.demo.persistence.entity.ClientEntity;
import com.ejercicio.demo.persistence.repository.ClientRepository;

@Service
public class ClientService {

    private final ClientRepository clientRepository;

    public ClientService(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    public List<ClientEntity> getAll(){
        return clientRepository.findAll();
        
    }

    public ClientEntity save(ClientEntity client){
        return clientRepository.save(client);
    }


    
    
}
