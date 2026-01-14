package org.ies.tierno;

import org.ies.tierno.apps.AirlineApp1;
import org.ies.tierno.readers.AirlineReader;
import org.ies.tierno.readers.FlightReader;
import org.ies.tierno.readers.PassengerReader;
import org.ies.tierno.readers.scanner.ScannerAirlineReader;
import org.ies.tierno.readers.scanner.ScannerFlightReader;
import org.ies.tierno.readers.scanner.ScannerPassengerReader;

import java.util.Scanner;

public class AirlineApp1Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PassengerReader passengerReader = new ScannerPassengerReader(scanner);
        FlightReader flightReader = new ScannerFlightReader(scanner, passengerReader);
        AirlineReader airlineReader = new ScannerAirlineReader(scanner, flightReader);
        AirlineApp1 airlineApp1 = new AirlineApp1(scanner, airlineReader);
        airlineApp1.run();
    }
}

