package tn.esprit.autoloc.controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.dto.ClientRequestDto;
import tn.esprit.autoloc.dto.ClientResponseDto;
import tn.esprit.autoloc.service.IClientService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping
public class ClientController {
    private final IClientService clientService;

    @GetMapping("/afficherTousClients")
    public List<Client> getAllClients(){
        return clientService.afficherTousClients();
    }

    @GetMapping("/afficherClient/{idClient}")
    public Client getClientById(@PathVariable Long idClient) {
        return clientService.afficherClientById(idClient);
    }

    @PostMapping("/ajouterClient")
    public Client ajouterClient(@RequestBody Client client) {
        return clientService.ajouterClient(client);
    }

    @PutMapping("/modifierClient")
    public Client modifierClient(@RequestBody Client client){
        return clientService.modifierClient(client);
    }

    @DeleteMapping("/supprimerClient/{idClient}")
    public void supprimerClient(@PathVariable Long idClient){
        clientService.supprimerClient(idClient);
    }

    @GetMapping("/afficherClientParEmail")
    public Client afficherClientParEmail(@RequestParam String email) {
        return clientService.afficherClientParEmail(email);
    }

    @GetMapping("/rechercherClientsParNom/{nom}")
    public List<Client> rechercherClientsParNom(@PathVariable String nom) {
        return clientService.rechercherClientsParNom(nom);
    }

    @PostMapping("/api/clients")
    @ResponseStatus(HttpStatus.CREATED)
    public ClientResponseDto ajouterClient(@Valid @RequestBody ClientRequestDto request) {
        return clientService.ajouterClient(request);
    }

    @GetMapping("/api/clients/{id}")
    public ClientResponseDto consulterClient(@PathVariable Long id) {
        return clientService.consulterClient(id);
    }
}
