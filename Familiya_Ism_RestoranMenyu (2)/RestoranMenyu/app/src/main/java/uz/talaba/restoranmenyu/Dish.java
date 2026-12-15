package uz.talaba.restoranmenyu;


/** Menyudagi bitta taom yoki ichimlik. */
public class Dish {
    public final int id;
    public final String name;
    public final String category;
    public final String description;
    public final int price;      // so'mda
    public final int imageRes;

    public Dish(int id, String name, String category, String description, int price, int imageRes) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.description = description;
        this.price = price;
        this.imageRes = imageRes;
    }
}
