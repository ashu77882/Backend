package com.cargill.silo.repository;

import com.cargill.silo.model.Grain;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface GrainRepository extends JpaRepository<Grain, Long> {
    Optional<Grain> findByName(String name);
}
