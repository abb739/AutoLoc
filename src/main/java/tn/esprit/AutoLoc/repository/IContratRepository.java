package tn.esprit.AutoLoc.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.AutoLoc.domain.Contrat;

public interface IContratRepository extends JpaRepository<Contrat, Long> {
    List<Contrat> findByReservationVehiculeIdVehicule(Long idVehicule);
}