package org.sebsy.bestioles.repository;

import org.sebsy.bestioles.model.Species;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface SpeciesRepository extends JpaRepository<Species, Integer> {

    Optional<Species> findFirstByCommonName(String commonName);
    List<Species> findByLatinNameContainingIgnoreCase(String latinName);

    @Query("SELECT s FROM Species s ORDER BY s.commonName")
    List<Species> findAllOrderByCommonName();

    @Query("SELECT s FROM Species s WHERE s.commonName LIKE :motif")
    List<Species> findByCommonNameLike(@Param("motif") String motif);
}
