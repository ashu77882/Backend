package com.cargill.silo.repository;

import com.cargill.silo.model.Silo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the Silo entity.
 * This interface provides all the standard database operations (CRUD - Create, Read, Update, Delete)
 * for Silo objects without needing any method implementations.
 */
@Repository
public interface SiloRepository extends JpaRepository<Silo, Long> {
    // No custom query methods are needed for this entity,
    // as all required operations are covered by JpaRepository.
}

