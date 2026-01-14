package org.ies.tierno.readers.random;

import org.ies.tierno.model.Passenger;
import org.ies.tierno.readers.PassengerReader;

import java.util.Random;

public class RandomePassengerReader implements PassengerReader {
    private final static String[] NAMES = {
            "Josh", "Luna", "Sofia", "Pepe", "Facundo", "Shayla", "Andy", "Ariana", "Naiara", "Jose", "Belen","Luis","Erick, Alberto"
    };
    private final static String[] SURNAMES = {
            "Romo", "Cedeño", "Diaz", "Carrasco", "Vazques", "Flores", "Saucas", "Duping", "Limpias"
    };

    private final Random random;

    public RandomePassengerReader(Random random) {
        this.random = random;
    }

    @Override
    public Passenger read() {
        String nif = random.nextInt(10000000, 99999999) + "X";
        int seat = random.nextInt(1,120);
        return new Passenger(nif,
                NAMES[random.nextInt(NAMES.length)],
                SURNAMES[random.nextInt(SURNAMES.length)],
                seat);
    }
}
