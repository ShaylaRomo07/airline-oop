package org.ies.tierno.readers.scanner;

import org.ies.tierno.model.Airline;
import org.ies.tierno.model.Flight;
import org.ies.tierno.readers.AirlineReader;
import org.ies.tierno.readers.FlightReader;

import java.util.Scanner;


public class ScannerAirlineReader implements AirlineReader {
    private final Scanner scanner;
    private final FlightReader flightReader;

    public ScannerAirlineReader(Scanner scanner, FlightReader flightReader) {
        this.scanner = scanner;
        this.flightReader = flightReader;
    }

    @Override
    public Airline read() {
        System.out.println("Informacion aerolinea");
        System.out.println("Nombre");
        String name = scanner.nextLine();
        System.out.println("Cuantos vuelos tiene programados");
        int numberOfFlights = scanner.nextInt();
        scanner.nextLine();
        Flight[] flights = new Flight[numberOfFlights];
        for (int i = 0; i < flights.length; i++) {
            flights[i] = flightReader.read();
        }
        return new Airline(name, flights);
    }
}
