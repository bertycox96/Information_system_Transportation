package com.hnure.interactive.services;

import com.hnure.interactive.models.Client;
import com.hnure.interactive.repository.ClientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;


@Service
public class UserService {
    private final ClientRepository clientRepository;

    @Autowired
    public UserService(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    public Optional<Client> login(String telephone, String password) {
        return clientRepository.findFirstByTelephoneAndPassword(telephone, password);
    }

    public void registration(Client client) {
        clientRepository.save(client);
    }

}
