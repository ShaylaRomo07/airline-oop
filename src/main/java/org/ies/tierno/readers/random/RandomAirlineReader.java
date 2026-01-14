package org.ies.tierno.readers.random;

import org.ies.tierno.model.Airline;
import org.ies.tierno.model.Flight;
import org.ies.tierno.readers.AirlineReader;
import org.ies.tierno.readers.FlightReader;

import java.util.Random;

public class RandomAirlineReader implements AirlineReader {
    public final String[] NAMES = {
            "Iberia", "LATAM", "American Airlines"
    };
    private final Random random;
    private final FlightReader flightReader;

    public RandomAirlineReader(Random random, FlightReader flightReader) {
        this.random = random;
        this.flightReader = flightReader;
    }

    @Override
    public Airline read() {
        Flight[] flights = new Flight[random.nextInt(10)];
        for (int i = 0; i < flights.length; i++) {
            flights[i] = flightReader.read();
        }
        return new Airline(
                NAMES[random.nextInt(NAMES.length)],
                flights
        );
    }
}
