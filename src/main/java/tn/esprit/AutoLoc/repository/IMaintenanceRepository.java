package tn.esprit.AutoLoc.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.AutoLoc.domain.Maintenance;

public interface IMaintenanceRepository extends JpaRepository<Maintenance, Long> {
    @Query("select m from Maintenance m where m.vehicule.idVehicule = :idVehicule")
    List<Maintenance> findByVehiculeIdVehicule(@Param("idVehicule") Long idVehicule);
}
