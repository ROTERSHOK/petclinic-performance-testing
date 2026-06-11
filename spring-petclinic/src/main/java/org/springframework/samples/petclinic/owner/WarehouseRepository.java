package org.springframework.samples.petclinic.owner;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WarehouseRepository extends JpaRepository<Warehouse, Integer> {

	Page<Warehouse> findByNameStartingWith(String name, Pageable pageable);

	Optional<Warehouse> findById(Integer id);

}
