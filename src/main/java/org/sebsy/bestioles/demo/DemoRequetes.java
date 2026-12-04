package org.sebsy.bestioles.demo;

import org.sebsy.bestioles.model.Sex;
import org.sebsy.bestioles.model.Species;
import org.sebsy.bestioles.repository.AnimalRepository;
import org.sebsy.bestioles.repository.PersonRepository;
import org.sebsy.bestioles.repository.RoleRepository;
import org.sebsy.bestioles.repository.SpeciesRepository;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Profile("requetes")
public class DemoRequetes implements ApplicationRunner {

    private final AnimalRepository animalRepository;
    private final PersonRepository personRepository;
    private final RoleRepository roleRepository;
    private final SpeciesRepository speciesRepository;

    public DemoRequetes(AnimalRepository animalRepository, PersonRepository personRepository,
                        RoleRepository roleRepository, SpeciesRepository speciesRepository) {
        this.animalRepository = animalRepository;
        this.personRepository = personRepository;
        this.roleRepository = roleRepository;
        this.speciesRepository = speciesRepository;
    }

    @Override
    public void run(ApplicationArguments args) {
        Species espece = speciesRepository.findFirstByCommonName("Chat").orElseThrow();

        //afficher("findFirstByCommonName(Chat)", speciesRepository.findFirstByCommonName("Chat"));
        //afficher("findByLatinNameContainingIgnoreCase(LUPUS)", speciesRepository.findByLatinNameContainingIgnoreCase("LUPUS"));
        //afficher("findByLastNameOrFirstName(Martin, Karim)", personRepository.findByLastNameOrFirstName("Martin", "Karim"));
        //afficher(" findByAgeGreaterThanEqual(30)", personRepository.findByAgeGreaterThanEqual(30));
        //afficher(" findByActive(true)", personRepository.findByActive(true));
        //afficher(" findAnimalsBySpecies(Chat)", animalRepository.findAnimalsBySpecies(espece));
        //afficher("findBySpeciesCommonName(Lapin)", animalRepository.findBySpeciesCommonName("Lapin"));
        //afficher("findByColorIn(Roux, Gris)", animalRepository.findByColorIn(List.of("Roux", "Gris")));
        //afficher("countBySex(F)", animalRepository.countBySex(Sex.F));
        afficher("findAllOrderByCommonName()", speciesRepository.findAllOrderByCommonName());
        afficher("findByCommonNameLike(C%)", speciesRepository.findByCommonNameLike("C%"));
        afficher("findByAgeEntre(25, 40)", personRepository.findByAgeEntre(25, 40));
        afficher("findByNameStartingWithNative(Ca)", animalRepository.findByNameStartingWithNative("Ca"));

    }

    private void afficher(String requete, Object resultat) {
        System.out.println(">>> " + requete + " = " + resultat);
    }
}