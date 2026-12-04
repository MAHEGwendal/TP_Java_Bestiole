package org.sebsy.bestioles.repository;

import org.sebsy.bestioles.model.Animal;
import org.sebsy.bestioles.model.Person;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface PersonRepository extends JpaRepository<Person, Integer> {
    List<Person> findByLastNameOrFirstName(String lastName, String firstName);
    List<Person>  findByAgeGreaterThanEqual(int age);
    List<Person> findByActive(boolean active);

    @Query("SELECT p FROM Person p WHERE p.age BETWEEN :min AND :max ORDER BY p.age")
    List<Person> findByAgeEntre(@Param("min") int min, @Param("max") int max);

    @Query("SELECT p FROM Person p WHERE :animal MEMBER OF p.animals")
    List<Person> findProprietaires(@Param("animal") Animal animal);
}
