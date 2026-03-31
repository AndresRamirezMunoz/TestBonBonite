package co.com.test.bonbonite.utils;

import java.util.ArrayList;
import java.util.List;

public class ManejoStrings {

    public static List<String> singularizar(String[] plurales) {
        List<String> singulares = new ArrayList<>();

        for (String frase : plurales) {
            String[] fragmentos = frase.split(" y | ");

            for (String palabra : fragmentos) {
                String limpia = palabra.trim();
                if (limpia.isEmpty()) continue;

                if (limpia.endsWith("es") && !limpia.endsWith("ses")) {
                    singulares.add(limpia.substring(0, limpia.length() - 2));
                } else if (limpia.endsWith("s")) {
                    singulares.add(limpia.substring(0, limpia.length() - 1));
                } else {
                    singulares.add(limpia);
                }
            }
        }
        return singulares;
    }
}
