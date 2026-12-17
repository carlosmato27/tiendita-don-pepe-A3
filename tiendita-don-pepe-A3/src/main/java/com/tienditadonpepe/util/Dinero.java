package com.tienditadonpepe.util;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

/** Importes en soles (S/). */
public final class Dinero {
    private static final DecimalFormatSymbols SIMBOLOS = DecimalFormatSymbols.getInstance(Locale.US);

    private Dinero() {
    }

    public static double redondear(double valor) {
        return BigDecimal.valueOf(valor).setScale(2, RoundingMode.HALF_UP).doubleValue();
    }

    public static BigDecimal aBigDecimal(double valor) {
        return BigDecimal.valueOf(redondear(valor)).setScale(2, RoundingMode.HALF_UP);
    }

    public static String soles(double valor) {
        return "S/ " + new DecimalFormat("#,##0.00", SIMBOLOS).format(redondear(valor));
    }

    public static String numero(double valor) {
        return new DecimalFormat("0.00", SIMBOLOS).format(redondear(valor));
    }
}
