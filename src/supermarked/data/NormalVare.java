package supermarked.data;

import java.time.LocalDate;

public class NormalVare extends Vare {

    // Konstruktør
    public NormalVare(String vareNummer, String navn, LocalDate prisSkiftDato, double pris, int antal, String enhed) {
        super(vareNummer, navn, prisSkiftDato, pris, antal, enhed);
    }

    @Override
    public double beregnPris(){
        return pris; // Skal ikke beregne nogen rabat
    }

    @Override
    public double getRabat(){
        return 0.0; // Ingen rabat på varer som ikke er nedsat
    }

    @Override
    public boolean paaTilbud(){
        return false; // Tjekker om produkt er nedsat - normale varer er ikke nedsatte
    }

    @Override
    public double getStandardPris(){
        return pris;
    }

}
