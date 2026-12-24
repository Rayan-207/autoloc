package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface VehiculeRepository extends JpaRepository<Vehicule,Long> {

    @Query("SELECT v FROM Vehicule v WHERE v.marque = :marque")
    List<Vehicule> findByMarque(@Param("marque") String marque);

    @Query("SELECT v FROM Vehicule v WHERE v.immatriculation = :immatriculation")
    Optional<Vehicule> findByImmatriculation(@Param("immatriculation") String immatriculation);

    @Query("SELECT v FROM Vehicule v WHERE v.statut = :statut")
    List<Vehicule> findByStatut(@Param("statut") StatutVehicule statut);

    @Query("SELECT v FROM Vehicule v WHERE v.tarifJournalier > :tarif")
    List<Vehicule> findByTarifJournalierSuperieur(@Param("tarif") BigDecimal tarif);

    @Query("SELECT COUNT(v) FROM Vehicule v WHERE v.statut = :statut")
    long compterParStatut(@Param("statut") StatutVehicule statut);
}
