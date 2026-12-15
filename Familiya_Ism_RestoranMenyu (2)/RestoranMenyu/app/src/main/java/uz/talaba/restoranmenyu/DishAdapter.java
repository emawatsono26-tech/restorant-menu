package uz.talaba.restoranmenyu;


import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;

/** Menyu ro'yxatidagi kartochkalarni chizadi. */
public class DishAdapter extends BaseAdapter {

    public interface OnAddListener {
        void onAdd(Dish dish);
    }

    private final Context context;
    private final OnAddListener listener;
    private final List<Dish> items = new ArrayList<>();

    public DishAdapter(Context context, OnAddListener listener) {
        this.context = context;
        this.listener = listener;
    }

    public void setItems(List<Dish> dishes) {
        items.clear();
        items.addAll(dishes);
        notifyDataSetChanged();
    }

    @Override
    public int getCount() {
        return items.size();
    }

    @Override
    public Dish getItem(int position) {
        return items.get(position);
    }

    @Override
    public long getItemId(int position) {
        return items.get(position).id;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View view = convertView;
        if (view == null) {
            view = LayoutInflater.from(context).inflate(R.layout.item_dish, parent, false);
        }
        final Dish dish = getItem(position);
        ((ImageView) view.findViewById(R.id.dishImage)).setImageResource(dish.imageRes);
        ((TextView) view.findViewById(R.id.dishName)).setText(dish.name);
        ((TextView) view.findViewById(R.id.dishDescription)).setText(dish.description);
        ((TextView) view.findViewById(R.id.dishPrice)).setText(Format.price(dish.price));

        Button add = (Button) view.findViewById(R.id.addButton);
        add.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                listener.onAdd(dish);
            }
        });
        return view;
    }
}
