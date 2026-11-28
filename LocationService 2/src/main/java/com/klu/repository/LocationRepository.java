
package com.klu.repository;

import com.klu.entity.Location;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface LocationRepository extends JpaRepository<Location, Long> {

    List<Location> findByResourceId(Long resourceId);

    List<Location> findByIncidentId(Long incidentId);
}
