package uz.talaba.restoranmenyu;


import android.content.Context;
import android.content.SharedPreferences;

/** Savat. Ma'lumot SharedPreferences'da saqlanadi, ilova yopilsa ham yo'qolmaydi. */
public final class Cart {
    public static final int MAX_QUANTITY = 99;
    private static final String FILE = "cart";

    private Cart() {
    }

    private static SharedPreferences prefs(Context context) {
        return context.getSharedPreferences(FILE, Context.MODE_PRIVATE);
    }

    public static int getQuantity(Context context, int dishId) {
        return prefs(context).getInt(String.valueOf(dishId), 0);
    }

    public static void setQuantity(Context context, int dishId, int quantity) {
        SharedPreferences.Editor editor = prefs(context).edit();
        if (quantity <= 0) {
            editor.remove(String.valueOf(dishId));
        } else {
            editor.putInt(String.valueOf(dishId), Math.min(quantity, MAX_QUANTITY));
        }
        editor.apply();
    }

    public static void add(Context context, int dishId, int quantity) {
        setQuantity(context, dishId, getQuantity(context, dishId) + quantity);
    }

    public static int totalCount(Context context) {
        int count = 0;
        for (Dish d : MenuData.all()) {
            count += getQuantity(context, d.id);
        }
        return count;
    }

    public static int totalPrice(Context context) {
        int sum = 0;
        for (Dish d : MenuData.all()) {
            sum += d.price * getQuantity(context, d.id);
        }
        return sum;
    }

    public static void clear(Context context) {
        prefs(context).edit().clear().apply();
    }
}
