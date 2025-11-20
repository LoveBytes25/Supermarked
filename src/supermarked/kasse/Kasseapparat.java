package supermarked.kasse;

import supermarked.data.Vare;

import java.util.*;

public class Kasseapparat {

    public Kasseapparat(){};

    public Kassebon scanKurv(Collection<Vare> kurv){
        Map<String, VareGruppe> vareGrupper = new HashMap<>();

        // Sørger for vi ved hvor mange vi har af hver vare
        for (Vare vare : kurv) {
            String varenr = vare.getVareNummer();

            if (!vareGrupper.containsKey(varenr)) {
                vareGrupper.put(varenr, new VareGruppe(vare));
            }
            vareGrupper.get(varenr).tilfoej();
        }

        List<Kassebonlinje> linjer = new ArrayList<>();

        for (VareGruppe gruppe : vareGrupper.values()) {
            linjer.add(new Kassebonlinje(gruppe.vare, gruppe.antal));
        }

        // Sortér linjerne alfabetisk
        linjer.sort(Comparator.comparing(Kassebonlinje::getNavn));

        return new Kassebon(linjer);
    }

    // Hjælpeklasse til at gruppere varerne og tilføje flere af samme vare
    private static class VareGruppe {
        Vare vare;
        int antal;

        VareGruppe(Vare vare){
            this.vare = vare;
            this.antal = 0;
        }

        void tilfoej(){
            antal++;
        }
    }
}
