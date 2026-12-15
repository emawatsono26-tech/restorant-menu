package uz.talaba.restoranmenyu;


import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

/** Narxni "35 000 so'm" ko'rinishida chiqaradi. */
public final class Format {
    private Format() {
    }

    public static String price(int value) {
        DecimalFormatSymbols symbols = new DecimalFormatSymbols(Locale.US);
        symbols.setGroupingSeparator(' ');
        return new DecimalFormat("#,###", symbols).format(value) + " so'm";
    }
}
