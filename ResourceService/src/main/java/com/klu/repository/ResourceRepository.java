
package com.klu.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.klu.entity.Resource;

public interface ResourceRepository extends JpaRepository<Resource, Long> {

}
