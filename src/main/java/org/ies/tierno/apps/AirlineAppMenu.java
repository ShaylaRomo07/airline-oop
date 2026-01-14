package org.ies.tierno.apps;


import org.ies.tierno.model.Airline;
import org.ies.tierno.readers.AirlineReader;
import org.ies.tierno.readers.AirlineReader;

import java.util.Scanner;


public class AirlineAppMenu {
    private final Scanner scanner;
    private final AirlineReader airlineReader;

    public AirlineAppMenu(Scanner scanner, AirlineReader airlineReader) {
        this.scanner = scanner;
        this.airlineReader = airlineReader;
    }

    public void run() {
        Airline airline = airlineReader.read();
        int option;
        do {
            System.out.println("Elige una opcion");
            System.out.println("    1.Mostrar todos los vuelos");
            System.out.println("    2.Mostrar vuelos de origen");
            System.out.println("    3.Mostrar vuelos de un pasajero");
            System.out.println("    4.Mostrar asiento de pasajero");
            System.out.println("    5.Cambiar asiento de pasajero");
            System.out.println("    6.Salir");
            option = scanner.nextInt();
            scanner.nextLine();
            if (option == 1) {
                showFlights(airline);
            } else if (option == 2) {
                showFlightFromOrigin(airline);
            } else if (option == 3) {
                showPassengerFlights(airline);
            } else if (option == 4) {
                showPassengerSeat(airline);
            } else if (option == 5) {
                updateSeat(airline);
            } else if (option == 6) {
                System.out.println("Saliendo....");
            } else {
                System.out.println("Opcion invalida");
                enter();
            }
        } while (option != 6);
    }

    public void showFlights(Airline airline) {
        airline.showFlights();
        enter();
    }

    public void showFlightFromOrigin(Airline airline) {
        System.out.println("De donde sale el vuelo?");
        String origin = scanner.nextLine();
        airline.showFlightFromOrigin(origin);
        enter();
    }

    public void showPassengerFlights(Airline airline) {
        System.out.println("Cual es su nif?");
        String nif = scanner.nextLine();
        airline.showPassengerFlights(nif);
        enter();
    }

    public void showPassengerSeat(Airline airline) {
        System.out.println("Cual es el numnero del vuelo");
        int flightNumber = scanner.nextInt();
        scanner.nextLine();
        System.out.println("Cual es su nif?");
        String nif = scanner.nextLine();
        int seat = airline.getPassengerSeat(flightNumber, nif);
        System.out.println("El asiento asignado es " + seat);
        enter();
    }

    public void updateSeat(Airline airline) {
        System.out.println("Cual es el numnero del vuelo");
        int flightNumber = scanner.nextInt();
        scanner.nextLine();
        System.out.println("Cual es su nif?");
        String nif = scanner.nextLine();
        airline.findFlight(flightNumber).findPassenger(nif).showInfo();
        System.out.println("A que asiento se desea cambiar");
        int seat = scanner.nextInt();
        scanner.nextLine();
        airline.updateSeatNumber(flightNumber, nif, seat);
        enter();
    }

    public void enter() {
        System.out.println();
        System.out.print("Enter para continuar....");
        scanner.nextLine();
    }


}
