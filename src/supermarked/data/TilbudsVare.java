package supermarked.data;

import java.time.LocalDate;

public class TilbudsVare extends Vare {
    private double standardPris;

    public TilbudsVare(String vareNummer, String navn, LocalDate prisSkiftDato, double pris, int antal, String enhed, double standardPris) {
        super(vareNummer, navn, prisSkiftDato, pris, antal, enhed);
        this.standardPris = standardPris;
    }

    @Override
    public double beregnPris() {
        return pris; // Returnerer tilbudsprisen
    }

    @Override
    public double getRabat(){
        return standardPris - pris; // Udregner rabatten
    }

    @Override
    public boolean paaTilbud(){
        return true; // Tilbudsvare
    }

    @Override
    public double getStandardPris(){
        return standardPris;
    }

    @Override
    public String toString(){
        return String.format("%s - %s (%.2f kr. - TILBUD! Normalpris: %.2f kr.)", vareNummer, navn, pris, standardPris);
    }

}
