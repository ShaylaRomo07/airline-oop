package org.ies.tierno.readers.scanner;

import org.ies.tierno.model.Flight;
import org.ies.tierno.model.Passenger;
import org.ies.tierno.readers.FlightReader;
import org.ies.tierno.readers.PassengerReader;

import java.util.Scanner;

public class ScannerFlightReader implements FlightReader {
    private final Scanner scanner;
    private final PassengerReader passengerReader;

    public ScannerFlightReader(Scanner scanner, PassengerReader passengerReader) {
        this.scanner = scanner;
        this.passengerReader = passengerReader;
    }
    @Override
    public Flight read() {
        System.out.println("Informacio vuelo");
        System.out.println("Numero de vuelo");
        int numberFlight = scanner.nextInt();
        scanner.nextLine();
        System.out.println("Origen");
        String origin = scanner.nextLine();
        System.out.println("Destino");
        String destination = scanner.nextLine();
        System.out.println("Puerta de embarque");
        String boardingGate = scanner.nextLine();
        System.out.println("Cuantos pasajeros hay");
        int numberOfPassengers = scanner.nextInt();
        scanner.nextLine();
        Passenger[] passengers = new Passenger[numberOfPassengers];
        for (int i = 0; i < passengers.length; i++) {
            passengers[i] = passengerReader.read();
        }
        return new Flight(numberFlight, origin, destination, boardingGate, passengers);
    }
}
