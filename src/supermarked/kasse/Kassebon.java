package supermarked.kasse;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class Kassebon {
    private List<Kassebonlinje> linjer;
    private LocalDateTime tidspunkt;
    private static final double MOMS = 0.25;

    public Kassebon(List<Kassebonlinje> linjer) {
        this.linjer = linjer;
        this.tidspunkt = LocalDateTime.now();
    }

    public double beregnTotal(){
        return linjer.stream().mapToDouble(Kassebonlinje::getTotalPris).sum();
    }

    public double beregnTotalRabat(){
        return linjer.stream().mapToDouble(Kassebonlinje::getTotalRabat).sum();
    }

    public double beregnMoms() {
        double total = beregnTotal();
        return total * MOMS / (1 + MOMS);
    }

    public void udskriv() {
        System.out.println("________________________________________");
        System.out.println("_______________KVITTERING_______________");
        System.out.println("________________________________________");
        System.out.println("Dato: " + tidspunkt.format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm")));
        System.out.println("________________________________________");
        System.out.println();

        for (Kassebonlinje linje : linjer){
            System.out.println(linje.getNavn());

            if (linje.getAntal() > 1){
                System.out.printf(" %d x %.2f kr.%28s%.2f kr.%n", linje.getAntal(), linje.getPrisPrStk(), "", linje.getTotalPris());
            } else {
                System.out.printf("%42s%.2f kr.%n", "", linje.getTotalPris());
            }

            if (linje.erPaaTilbud()) {
                System.out.printf(" Nedsat! (Normalpris: %.2f kr.)%n", linje.getNormalPris());
                System.out.printf(" Rabat:%35s-%.2f kr.%n", "", linje.getTotalRabat());
            }

            System.out.println();
        }

        System.out.println("________________________________________");

        double totalRabat = beregnTotalRabat();
        if (totalRabat > 0) {
            System.out.printf("Totalt sparet: %30s-%.2f kr.%n", "", totalRabat);
            System.out.println();
        }

        double total = beregnTotal();
        double moms = beregnMoms();

        System.out.printf("TOTAL: %36s%.2f kr.%n", "", total);
        System.out.printf("Moms (25%):%24s%.2f kr.%n", "", moms);

        System.out.println("________________________________________");
        if (totalRabat > 0) {
            System.out.printf("%n Du sparede i alt %.2f kr.!%n%n", totalRabat);
        }
        System.out.println("         Tak fordi du handlede hos os!          ");
    }
}
