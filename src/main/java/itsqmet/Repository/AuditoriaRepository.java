package itsqmet.Repository;

import itsqmet.Entity.AuditoriaVehiculo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AuditoriaRepository extends JpaRepository<AuditoriaVehiculo, Long> {

    // Devuelve los últimos registros ordenados por fecha descendente
    List<AuditoriaVehiculo> findTop20ByOrderByFechaAccionDesc();
}
