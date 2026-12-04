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

    List<Animal> findBySexAndSpeciesCommonNameAndColorIsNotNull(Sex sex, String commonName);

    @Query("SELECT a FROM Animal a WHERE a.sex = :sex AND a.species.commonName = :espece AND a.color IS NOT NULL")
    List<Animal> findMalesColores(@Param("sex") Sex sex, @Param("espece") String espece);

    @Query("SELECT a FROM Animal a WHERE NOT EXISTS (SELECT p FROM Person p WHERE a MEMBER OF p.animals)")
    List<Animal> findSansProprietaire();

    @Query("SELECT CASE WHEN COUNT(p) > 0 THEN true ELSE false END FROM Person p WHERE :animal MEMBER OF p.animals")
    boolean aUnProprietaire(@Param("animal") Animal animal);
}
