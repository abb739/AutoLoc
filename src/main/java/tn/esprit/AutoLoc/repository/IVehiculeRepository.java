package tn.esprit.AutoLoc.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.AutoLoc.domain.Vehicule;

public interface IVehiculeRepository extends JpaRepository<Vehicule, Long> {
    @Query("select v from Maintenance m join m.vehicule v where m.idMaintenance = :idMaintenance")
    Optional<Vehicule> findVehiculeByMaintenanceIdJPQL(@Param("idMaintenance") Long idMaintenance);

    @Query(value = "select v.* from vehicule v "
            + "join maintenance m on m.vehicule_id_vehicule = v.id_vehicule "
            + "where m.id_maintenance = :idMaintenance", nativeQuery = true)
    Optional<Vehicule> findVehiculeByMaintenanceIdSQL(@Param("idMaintenance") Long idMaintenance);
}