package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.web.dto.ClientRequestDto;
import tn.esprit.autoloc.web.dto.ClientResponseDto;

import java.util.List;

public interface IClientService {
    Client create(Client client);
    Client update(Long id, Client client);
    void delete(Long id);
    Client findById(Long id);
    List<Client> findAll();

    // ===== DTO =====
    ClientResponseDto ajouterClient(ClientRequestDto dto);
    ClientResponseDto getClient(Long id);
}
