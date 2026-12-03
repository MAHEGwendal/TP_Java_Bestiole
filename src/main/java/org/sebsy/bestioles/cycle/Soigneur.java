package org.sebsy.bestioles.cycle;

import java.util.List;

import org.springframework.stereotype.Component;

@Component
public class Soigneur {

    private final Registre registre;

    public Soigneur(Registre registre) {
        this.registre = registre;
    }

    public String soigner(String animal) {
        return animal + " soigné";
    }

    public List<String> tourneeDeSoins() {
        return registre.pensionnaires().stream().map(this::soigner).toList();
    }
}
