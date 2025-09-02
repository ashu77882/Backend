package com.cargill.silo.repository;

import com.cargill.silo.model.Grain;
import com.cargill.silo.model.Silo;
import com.cargill.silo.model.SiloInventory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Spring Data JPA repository for the SiloInventory entity.
 * This interface handles database operations for tracking grain quantities in silos.
 */
@Repository
public interface SiloInventoryRepository extends JpaRepository<SiloInventory, Long> {

    /**
     * Finds all inventory records for a specific silo.
     * Spring Data JPA automatically implements this method based on its name.
     *
     * @param silo The Silo entity to find inventory for.
     * @return A list of all SiloInventory records associated with the given silo.
     */
    List<SiloInventory> findBySilo(Silo silo);

    /**
     * Finds a specific inventory record for a given silo and a given grain.
     * This is crucial for updating the quantity of a specific grain in a silo.
     *
     * @param silo The Silo entity.
     * @param grain The Grain entity.
     * @return An Optional containing the SiloInventory if found, otherwise empty.
     */
    Optional<SiloInventory> findBySiloAndGrain(Silo silo, Grain grain);

}

