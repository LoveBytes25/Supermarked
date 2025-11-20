package supermarked.data;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class LoadVare {
    private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public static Collection<Vare> indlaesAlleVarer(String varerFilepath, String tilbudFilepath) throws IOException {

        // Sørger for at indlæse alle normale varer først
        Map<String, NormalVare> normaleVarer = indlaesNormaleVarer(varerFilepath);

        // Indlæser derefter tilbudsvarer
        Map<String, TilbudsVare> tilbudsVarer = indlaesTilbudsVarer(tilbudFilepath, normaleVarer);

        // Samler alle varer i en collection som bliver implementeret som en arrayliste
        Collection<Vare> alleVarer = new ArrayList<>();

        // Gennemgår alle normalevarer og sørger for at vælge tilbudsvarer, når muligt
        // Tilføjer til sidst varen til arraylisten alleVarer
        for (NormalVare normalVare : normaleVarer.values()) {
            String varenr = normalVare.getVareNummer();

            if (tilbudsVarer.containsKey(varenr)) {
                alleVarer.add(tilbudsVarer.get(varenr));
            } else {
                alleVarer.add(normalVare);
            }
        }

        return alleVarer;
    }

    private static Map<String, NormalVare> indlaesNormaleVarer (String filePath) throws IOException{
        Map<String, NormalVare> varer = new HashMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))){
            br.readLine();

            String linje;
            while ((linje = br.readLine()) != null){
                NormalVare vare = parseNormalVare(linje);
                if (vare != null) {
                    varer.put(vare.getVareNummer(), vare);
                }
            }
        }

        return varer;
    }

    private static Map<String, TilbudsVare> indlaesTilbudsVarer (String filePath, Map<String, NormalVare> normaleVarer) throws IOException {
        Map<String, TilbudsVare> varer = new HashMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))){
            br.readLine();

            String linje;
            while((linje = br.readLine()) != null){
                TilbudsVare vare = parseTilbudsVare(linje, normaleVarer);
                if (vare != null){
                    varer.put(vare.getVareNummer(), vare);
                }
            }
        }

        return varer;
    }

    private static NormalVare parseNormalVare(String linje){
        try {
            // Seperér dele ved semikolon i filer
            String[] dele = linje.split(";");

            // Gem variable efter formatet:
            // id;name;priceDate;price;isBudgetBrand;quantity;unit;isWeighted;isBio;isAvailable, men ignorér is budget brand

            String varenummer = dele[0].trim();
            String navn = dele[1].trim();
            LocalDate dato = LocalDate.parse(dele[2].trim(), DATE_TIME_FORMATTER);
            double pris = Double.parseDouble(dele[3].trim());
            int antal = Integer.parseInt(dele[5].trim());
            String enhed = dele[6].trim();

            return new NormalVare(varenummer,navn,dato,pris,antal,enhed);
        } catch (Exception e) {
            System.err.println("Forsøgte at parse linje: " + linje + ".\n Tjek venligst at alting står korrekt");
            return null;
        }
    }

    private static TilbudsVare parseTilbudsVare(String linje, Map<String, NormalVare> normaleVarer){
        try {
            String[] dele = linje.split(";");

            String varenummer = dele[0].trim();
            String navn = dele[1].trim();
            LocalDate dato = LocalDate.parse(dele[2].trim(), DATE_TIME_FORMATTER);
            double tilbudsPris = Double.parseDouble(dele[3].trim());
            int antal = Integer.parseInt(dele[4].trim());
            String enhed = dele[5].trim();

            NormalVare normalVare = normaleVarer.get(varenummer);
            double normalPris = (normalVare != null) ? normalVare.getPris() : tilbudsPris;

            return new TilbudsVare(varenummer, navn, dato, tilbudsPris, antal, enhed, normalPris);
        } catch (Exception e){
            System.err.println("Forsøgte at parse linje: " + linje + ".\n Tjek venligst at alting står korrekt");
            return null;
        }
    }

}
