package org.sebsy.bestioles.repository;

import org.sebsy.bestioles.model.Animal;
import org.sebsy.bestioles.model.Sex;
import org.sebsy.bestioles.model.Species;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface AnimalRepository extends JpaRepository<Animal, Integer> {
    List<Animal> findAnimalsBySpecies(Species species);
    List<Animal> findAnimalsByName(String name);
    List<Animal> findBySpeciesCommonName(String commonName);
    List<Animal> findByColorIn(List<String> colors);
    int countBySex(Sex sex);

    @Query(value = "SELECT * FROM animal WHERE name LIKE CONCAT(:prefixe, '%')", nativeQuery = true)
    List<Animal> findByNameStartingWithNative(@Param("prefixe") String prefixe);
}
