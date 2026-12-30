package it.corsia.gestionale.campagne;

import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

interface CriterioPredefinitoRepository extends JpaRepository<CriterioPredefinito, UUID> {

    List<CriterioPredefinito> findAllByOrderByPosizione();
}
