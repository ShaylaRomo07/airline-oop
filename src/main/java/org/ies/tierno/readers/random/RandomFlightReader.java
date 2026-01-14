package org.ies.tierno.readers.random;

import org.ies.tierno.model.Flight;
import org.ies.tierno.model.Passenger;
import org.ies.tierno.readers.FlightReader;
import org.ies.tierno.readers.PassengerReader;

import java.util.Random;

public class RandomFlightReader implements FlightReader {
    public final String[] PLACES = {
            "España", "Ecuador", "Argentina", "Bolivia", "Peru", "Mexico", "EEUU", "Suiza"
    };
    private final Random random;
    private final PassengerReader passengerReader;

    public RandomFlightReader(Random random, PassengerReader passengerReader) {
        this.random = random;
        this.passengerReader = passengerReader;
    }

    @Override
    public Flight read() {
        Passenger[] passengers = new Passenger[random.nextInt(1,120)];
        for (int i = 0; i < passengers.length; i++) {
            passengers[i] = passengerReader.read();
        }
        String origin=PLACES[random.nextInt(PLACES.length)];
        String destination=PLACES[random.nextInt(PLACES.length)];
        while (origin.equals(destination)){
            destination=PLACES[random.nextInt(PLACES.length)];
        }
        return new Flight(
                random.nextInt(1,999),
                origin,
                destination,
                "A" + random.nextInt(10),
                passengers
        );
    }
}


