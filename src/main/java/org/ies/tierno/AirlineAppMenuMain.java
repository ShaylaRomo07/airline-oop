package org.ies.tierno;

import org.ies.tierno.apps.AirlineAppMenu;
import org.ies.tierno.readers.AirlineReader;
import org.ies.tierno.readers.FlightReader;
import org.ies.tierno.readers.PassengerReader;
import org.ies.tierno.readers.random.RandomAirlineReader;
import org.ies.tierno.readers.random.RandomFlightReader;
import org.ies.tierno.readers.random.RandomePassengerReader;

import java.util.Random;
import java.util.Scanner;

public class AirlineAppMenuMain {
    public static void main(String[] args) {
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);
        PassengerReader passengerReader = new RandomePassengerReader(random);
        FlightReader flightReader = new RandomFlightReader(random, passengerReader);
        AirlineReader airlineReader = new RandomAirlineReader(random, flightReader);
        AirlineAppMenu airlineAppMenu = new AirlineAppMenu(scanner, airlineReader);
        airlineAppMenu.run();
    }
}

