package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.autoloc.domain.Paiement;

import java.util.List;

public interface PaimentRepository extends JpaRepository<Paiement,Long> {

    @Query("SELECT p FROM Paiement p WHERE p.contrat.idContrat = :idContrat")
    List<Paiement> rechercherParContrat(@Param("idContrat") Long idContrat);
}
