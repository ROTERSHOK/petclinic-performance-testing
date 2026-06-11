package org.springframework.samples.petclinic.owner;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface GolemTypeRepository extends JpaRepository<GolemType, Integer> {

	@Query("SELECT ptype FROM GolemType ptype ORDER BY ptype.name")
	List<GolemType> findGolemTypes();

}
