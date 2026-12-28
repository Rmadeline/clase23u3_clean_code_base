import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class AnalizadorCalidad {

    private static final int LIMITE_LINEAS_BLOQUE = 20;
    private static final Pattern PATRON_CATCH_VACIO =
            Pattern.compile("catch\\s*\\([^)]*\\)\\s*\\{\\s*\\}");
    private static final Pattern PATRON_VAR_UNA_LETRA =
            Pattern.compile("\\b(?:int|double|float|long|String|boolean|char)\\s+([a-zA-Z])\\s*(=|;)");

    public List<String> analizar(String[] lineas) {
        List<String> alertas = new ArrayList<>();
        if (lineas == null) {
            return alertas;
        }

        if (lineas.length > LIMITE_LINEAS_BLOQUE) {
            alertas.add("Alerta (c): Bloque extenso detectado (" + lineas.length
                    + " lineas, maximo recomendado: " + LIMITE_LINEAS_BLOQUE + ").");
        }

        StringBuilder contenidoCompleto = new StringBuilder();
        for (int i = 0; i < lineas.length; i++) {
            String linea = lineas[i] == null ? "" : lineas[i];
            contenidoCompleto.append(linea).append("\n");

            Matcher matcherVar = PATRON_VAR_UNA_LETRA.matcher(linea);
            while (matcherVar.find()) {
                String nombreVar = matcherVar.group(1);
                alertas.add("Alerta (b): Variable de una sola letra '" + nombreVar
                        + "' en la linea " + (i + 1) + ".");
            }
        }

        Matcher matcherCatch = PATRON_CATCH_VACIO.matcher(contenidoCompleto.toString());
        while (matcherCatch.find()) {
            alertas.add("Alerta (a): Bloque catch vacio detectado.");
        }

        return alertas;
    }
}
