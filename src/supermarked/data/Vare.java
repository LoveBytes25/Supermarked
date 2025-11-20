package supermarked.data;

import java.time.LocalDate;

public abstract class Vare {
    protected String vareNummer;
    protected String navn;
    protected LocalDate prisSkiftDato;
    protected double pris;
    protected int antal;
    protected String enhed;

    // Konstruktør
    public Vare(String vareNummer, String navn, LocalDate prisSkiftDato, double pris, int antal, String enhed) {
        this.vareNummer = vareNummer;
        this.navn = navn;
        this.prisSkiftDato = prisSkiftDato;
        this.pris = pris;
        this.antal = antal;
        this.enhed = enhed;
    }

    // Metoder der skal implementeres
    public abstract double beregnPris();

    public abstract double getRabat();

    public abstract boolean paaTilbud();

    public abstract double getStandardPris();

    // Getters
    public String getVareNummer() {
        return vareNummer;
    }

    public String getNavn() {
        return navn;
    }

    public LocalDate getPrisSkiftDato() {
        return prisSkiftDato;
    }

    public double getPris() {
        return pris;
    }

    public int getAntal() {
        return antal;
    }

    public String getEnhed() {
        return enhed;
    }

    @Override
    public String toString(){
        return String.format("%s - %s (%.2f kr.)", vareNummer, navn, beregnPris());
    }
}
