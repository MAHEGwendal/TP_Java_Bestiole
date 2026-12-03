package org.sebsy.bestioles.cycle;

import java.util.List;

import org.springframework.stereotype.Component;

@Component
public class Chenil {

    private final Registre registre;
    private final Soigneur soigneur;

    public Chenil(Registre registre, Soigneur soigneur) {
        this.registre = registre;
        this.soigneur = soigneur;
    }

    public List<String> pensionnaires() {
        return registre.pensionnaires();
    }

    public String admettre(String animal) {
        return soigneur.soigner(animal);
    }
}
