package uz.talaba.restoranmenyu;


import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Menyu ma'lumotlari. Yangi taom qo'shish uchun shu ro'yxatga bitta qator yozing. */
public final class MenuData {
    public static final String ALL = "Barchasi";
    public static final String MILLIY = "Milliy taomlar";
    public static final String SALAT = "Salatlar";
    public static final String FASTFOOD = "Fast food";
    public static final String ICHIMLIK = "Ichimliklar";
    public static final String DESERT = "Desertlar";

    public static final String[] CATEGORIES = {ALL, MILLIY, SALAT, FASTFOOD, ICHIMLIK, DESERT};

    private static final List<Dish> DISHES = create();

    private MenuData() {
    }

    private static List<Dish> create() {
        List<Dish> list = new ArrayList<>();
        list.add(new Dish(1, "Osh (palov)", MILLIY,
                "Lazer guruch, mol go'shti, sabzi, no'xat va mayizdan tayyorlangan an'anaviy o'zbek oshi.", 35000, R.drawable.dish_osh));
        list.add(new Dish(2, "Lag'mon", MILLIY,
                "Qo'lda cho'zilgan xamir, go'sht va sabzavotli qayla.", 32000, R.drawable.dish_lagmon));
        list.add(new Dish(3, "Manti (5 dona)", MILLIY,
                "Bug'da pishirilgan, go'sht va piyozli manti. Qatiq bilan beriladi.", 30000, R.drawable.dish_manti));
        list.add(new Dish(4, "Somsa", MILLIY,
                "Tandirda pishgan, go'shtli qatlama somsa.", 12000, R.drawable.dish_somsa));
        list.add(new Dish(5, "Shashlik", MILLIY,
                "Cho'g'da pishirilgan mol go'shti, piyoz bilan.", 18000, R.drawable.dish_shashlik));
        list.add(new Dish(6, "Achchiq-chuchuk", SALAT,
                "Pomidor, piyoz va qalampirli yengil salat.", 12000, R.drawable.dish_achchiq));
        list.add(new Dish(7, "Sezar salati", SALAT,
                "Tovuq go'shti, salat bargi, pishloq va quritilgan non.", 38000, R.drawable.dish_sezar));
        list.add(new Dish(8, "Burger", FASTFOOD,
                "Mol go'shtli kotlet, pishloq, pomidor va maxsus sous.", 34000, R.drawable.dish_burger));
        list.add(new Dish(9, "Pitsa Margarita", FASTFOOD,
                "Pomidor sousi, motsarella pishlog'i va rayhon.", 55000, R.drawable.dish_pitsa));
        list.add(new Dish(10, "Kartoshka fri", FASTFOOD,
                "Tillarang qovurilgan kartoshka, ketchup bilan.", 18000, R.drawable.dish_fri));
        list.add(new Dish(11, "Ko'k choy", ICHIMLIK,
                "Bir choynak xushbo'y ko'k choy.", 6000, R.drawable.dish_choy));
        list.add(new Dish(12, "Kapuchino", ICHIMLIK,
                "Espresso va sut ko'pigidan tayyorlangan qahva.", 22000, R.drawable.dish_kofe));
        list.add(new Dish(13, "Limonad", ICHIMLIK,
                "Limon va yalpizli muzdek ichimlik.", 20000, R.drawable.dish_limonad));
        list.add(new Dish(14, "Chizkeyk", DESERT,
                "Yumshoq pishloqli tort, qulupnay bilan.", 28000, R.drawable.dish_chizkeyk));
        list.add(new Dish(15, "Muzqaymoq", DESERT,
                "Uch xil ta'mli muzqaymoq.", 20000, R.drawable.dish_muzqaymoq));
        return Collections.unmodifiableList(list);
    }

    public static List<Dish> all() {
        return DISHES;
    }

    public static Dish findById(int id) {
        for (Dish d : DISHES) {
            if (d.id == id) {
                return d;
            }
        }
        return null;
    }
}
