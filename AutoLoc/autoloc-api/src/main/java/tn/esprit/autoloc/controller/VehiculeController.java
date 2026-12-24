package tn.esprit.autoloc.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.service.IVehiculeService;

import java.math.BigDecimal;
import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping
public class VehiculeController {
    private final IVehiculeService vehiculeService;

    @GetMapping("/afficherTousVehicules")
    public List<Vehicule> getAllVehicules(){
        return vehiculeService.afficherTousVehicule();
    }

    @GetMapping("/afficherVehicule/{idVehicule}")
    public Vehicule getVehiculeById(@PathVariable Long idVehicule) {
        return vehiculeService.AfficherVehiculeById(idVehicule);
    }

    @PostMapping("/ajouterVehicule")
    public Vehicule ajouterVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.ajouterVehicule(vehicule);
    }

    @PutMapping("/modifierVehicule")
    public Vehicule modifierVehicule(@RequestBody Vehicule vehicule){
        return vehiculeService.modifierVehicule(vehicule);
    }

    @DeleteMapping("/supprimerVehicule/{idVehicule}")
    public void supprimerVehicule(@PathVariable Long idVehicule){
        vehiculeService.supprimerVehicule(idVehicule);
    }

    @PutMapping("/affecterEquipement/{idVehicule}/{idEquipement}")
    public Vehicule affecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.affecterEquipement(idVehicule, idEquipement);
    }

    @PutMapping("/desaffecterEquipement/{idVehicule}/{idEquipement}")
    public Vehicule desaffecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.desaffecterEquipement(idVehicule, idEquipement);
    }
    @GetMapping("/rechercherParMarque/{marque}")
    public List<Vehicule> afficherVehiculesMarque(@PathVariable String marque) {
        return vehiculeService.retournerVehiculesParMarque(marque);
    }

    @GetMapping("/afficherVehiculeParImmatriculation/{immatriculation}")
    public Vehicule afficherVehiculeParImmatriculation(@PathVariable String immatriculation) {
        return vehiculeService.afficherVehiculeParImmatriculation(immatriculation);
    }

    @GetMapping("/afficherVehiculesParStatut/{statut}")
    public List<Vehicule> afficherVehiculesParStatut(@PathVariable StatutVehicule statut) {
        return vehiculeService.afficherVehiculesParStatut(statut);
    }

    @GetMapping("/afficherVehiculesTarifSuperieur/{tarif}")
    public List<Vehicule> afficherVehiculesTarifSuperieur(@PathVariable BigDecimal tarif) {
        return vehiculeService.afficherVehiculesTarifSuperieur(tarif);
    }

    @GetMapping("/compterVehiculesParStatut/{statut}")
    public long compterVehiculesParStatut(@PathVariable StatutVehicule statut) {
        return vehiculeService.compterVehiculesParStatut(statut);
    }
}
