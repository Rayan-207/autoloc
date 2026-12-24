package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.autoloc.domain.Client;

import java.util.List;
import java.util.Optional;

public interface ClientRepository extends JpaRepository <Client,Long> {

    @Query("SELECT c FROM Client c WHERE c.email = :email")
    Optional<Client> findByEmail(@Param("email") String email);

    @Query("SELECT c FROM Client c WHERE c.nom = :nom")
    List<Client> rechercherParNom(@Param("nom") String nom);
}