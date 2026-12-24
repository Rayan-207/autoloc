package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.dto.ClientRequestDto;
import tn.esprit.autoloc.dto.ClientResponseDto;

import java.util.List;

public interface IClientService {
    Client ajouterClient(Client client);

    Client modifierClient(Client client);

    List<Client> afficherTousClients();

    Client afficherClientById(Long id);

    void supprimerClient(Long id);

    Client afficherClientParEmail(String email);

    List<Client> rechercherClientsParNom(String nom);

    ClientResponseDto ajouterClient(ClientRequestDto request);

    ClientResponseDto consulterClient(Long id);
}
