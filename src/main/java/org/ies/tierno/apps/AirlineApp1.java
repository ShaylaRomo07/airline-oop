package org.ies.tierno.apps;


import org.ies.tierno.model.Airline;
import org.ies.tierno.model.Flight;
import org.ies.tierno.model.Passenger;
import org.ies.tierno.readers.AirlineReader;

import java.util.Scanner;


public class AirlineApp1 implements App {
    private final Scanner scanner;
    private final AirlineReader airlineReader;

    public AirlineApp1(Scanner scanner, AirlineReader airlineReader) {
        this.scanner = scanner;
        this.airlineReader = airlineReader;
    }

    @Override
    public void run() {
        Airline airline = airlineReader.read();
        System.out.println("Qué numero de vuelo busca");
        int flightNumber = scanner.nextInt();
        scanner.nextLine();
        Flight flight = airline.findFlight(flightNumber);
        if (flight == null) {
            System.out.println("Parece hubo un error");
        } else {
            System.out.println("Introduzca su nif");
            String nif = scanner.nextLine();
            Passenger passenger = flight.findPassenger(nif);
            if (passenger == null) {
                System.out.println("Parece hubo un error");
            } else {
                passenger.showInfo();
                System.out.println("A que asiento desea cambiarse este pasajero");
                int seatNumber = scanner.nextInt();
                scanner.nextLine();
                airline.updateSeatNumber(flightNumber, nif, seatNumber);
                passenger.showInfo();
            }
        }
    }
}
