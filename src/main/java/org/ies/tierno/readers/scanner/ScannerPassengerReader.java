package org.ies.tierno.readers.scanner;

import org.ies.tierno.model.Passenger;
import org.ies.tierno.readers.PassengerReader;

import java.util.Scanner;

public class ScannerPassengerReader implements PassengerReader {
    private final Scanner scanner;

    public ScannerPassengerReader(Scanner scanner) {
        this.scanner = scanner;
    }

    @Override
    public Passenger read() {
        System.out.println("Informacion del pasajero");
        System.out.println("NIF");
        String nif = scanner.nextLine();
        System.out.println("Nombre");
        String name = scanner.nextLine();
        System.out.println("Apellido");
        String surname = scanner.nextLine();
        System.out.println("Asiento");
        int seatNumber = scanner.nextInt();
        scanner.nextLine();
        return new Passenger(nif, name, surname, seatNumber);
    }
}
