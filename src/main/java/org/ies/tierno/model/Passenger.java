package org.ies.tierno.model;


public class Passenger {
    private String nif;
    private String name;
    private String surname;
    private int seat;

    public Passenger(String nif, String name, String surname, int seat) {
        this.nif = nif;
        this.name = name;
        this.surname = surname;
        this.seat = seat;
    }

    public String getNif() {
        return nif;
    }

    public void setNif(String nif) {
        this.nif = nif;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public int getSeat() {
        return seat;
    }

    public void setSeat(int seat) {
        this.seat = seat;
    }

    public void showInfo() {
        System.out.println("        NIF: " + nif);
        System.out.println("        Nombre: " + surname + ", " + name);
        System.out.println("        Asiento: " + seat);
    }

}
