package com.thalesfreitas.barber.barber_manager.service;

import com.thalesfreitas.barber.barber_manager.model.Client;
import com.thalesfreitas.barber.barber_manager.repository.ClientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClientService {
    @Autowired
    private ClientRepository clientRepository;

    public List<Client> findAll() {
        return clientRepository.findAll();
    }

    public Client save(Client client) { return clientRepository.save(client); }

    public Client update(Long id, Client client) {
        if(clientRepository.existsById(id)) {
            client.setId(id);
            return clientRepository.save(client);
        }
        throw new RuntimeException("Cliente não encontrado!");
    }

    public void deleteById(Long id) {
        clientRepository.deleteById(id);
    }

}