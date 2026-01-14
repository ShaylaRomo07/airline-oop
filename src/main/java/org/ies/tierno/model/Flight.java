package org.ies.tierno.model;

import java.util.Arrays;
import java.util.Objects;

public class Flight {
    private int numberFlight;
    private String origin;
    private String destination;
    private String boardingGate;
    private Passenger[] passengers;

    public Flight(int numberFlight, String origin, String destination, String boardingGate, Passenger[] passengers) {
        this.numberFlight = numberFlight;
        this.origin = origin;
        this.destination = destination;
        this.boardingGate = boardingGate;
        this.passengers = passengers;
    }

    public void showInfo() {
        System.out.println("    Número de vuelo: " + numberFlight);
        System.out.println("    Sale de:" + origin);
        System.out.println("    Llega a: " + destination);
        System.out.println("    Puerta de embarque: " + boardingGate);
        System.out.println("    PASAJEROS:");
        int n = 1;
        for (Passenger passenger : passengers) {
            System.out.println("        Pasajero " + n + ":");
            passenger.showInfo();
            n++;
        }
    }

    public boolean hasPassenger(String nif) {
        for (Passenger passenger : passengers) {
            if (passenger.getNif().equals(nif)) {
                return true;
            }
        }
        return false;
    }

    public Passenger findPassenger(String nif) {
        for (Passenger passenger : passengers) {
            if (passenger.getNif().equals(nif)) {
                return passenger;
            }
        }
        return null;
    }

    public int getNumberFlight() {
        return numberFlight;
    }

    public void setNumberFlight(int numberFlight) {
        this.numberFlight = numberFlight;
    }

    public String getOrigin() {
        return origin;
    }

    public void setOrigin(String origin) {
        this.origin = origin;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public String getBoardingGate() {
        return boardingGate;
    }

    public void setBoardingGate(String boardingGate) {
        this.boardingGate = boardingGate;
    }

    public Passenger[] getPassengers() {
        return passengers;
    }

    public void setPassengers(Passenger[] passengers) {
        this.passengers = passengers;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Flight flight = (Flight) o;
        return numberFlight == flight.numberFlight && Objects.equals(origin, flight.origin) && Objects.equals(destination, flight.destination) && Objects.equals(boardingGate, flight.boardingGate) && Objects.deepEquals(passengers, flight.passengers);
    }

    @Override
    public int hashCode() {
        return Objects.hash(numberFlight, origin, destination, boardingGate, Arrays.hashCode(passengers));
    }

    @Override
    public String toString() {
        return "Flight{" +
                "numberFlight=" + numberFlight +
                ", origin='" + origin + '\'' +
                ", destination='" + destination + '\'' +
                ", boardingGate='" + boardingGate + '\'' +
                ", passengers=" + Arrays.toString(passengers) +
                '}';
    }
}
