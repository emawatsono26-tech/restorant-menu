package uz.talaba.restoranmenyu;


import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.GridView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/** Bosh oyna: kategoriyalar, qidiruv va taomlar ro'yxati. */
public class MainActivity extends Activity {

    private static final String KEY_CATEGORY = "category";

    private DishAdapter adapter;
    private LinearLayout categoryBar;
    private EditText searchInput;
    private Button cartButton;
    private String selectedCategory = MenuData.ALL;
    private Toast toast;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        if (savedInstanceState != null) {
            selectedCategory = savedInstanceState.getString(KEY_CATEGORY, MenuData.ALL);
        }

        categoryBar = (LinearLayout) findViewById(R.id.categoryBar);
        searchInput = (EditText) findViewById(R.id.searchInput);
        cartButton = (Button) findViewById(R.id.cartButton);

        adapter = new DishAdapter(this, new DishAdapter.OnAddListener() {
            @Override
            public void onAdd(Dish dish) {
                Cart.add(MainActivity.this, dish.id, 1);
                updateCartButton();
                showMessage(getString(R.string.added_to_cart, dish.name));
            }
        });

        GridView grid = (GridView) findViewById(R.id.menuGrid);
        grid.setAdapter(adapter);
        grid.setEmptyView(findViewById(R.id.emptyText));
        grid.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Intent intent = new Intent(MainActivity.this, DetailActivity.class);
                intent.putExtra(DetailActivity.EXTRA_DISH_ID, adapter.getItem(position).id);
                startActivity(intent);
            }
        });

        searchInput.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filter();
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        cartButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, CartActivity.class));
            }
        });

        createCategoryButtons();
        filter();
    }

    @Override
    protected void onRestoreInstanceState(Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        filter();
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateCartButton();
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString(KEY_CATEGORY, selectedCategory);
    }

    private void createCategoryButtons() {
        LayoutInflater inflater = LayoutInflater.from(this);
        for (final String category : MenuData.CATEGORIES) {
            TextView chip = (TextView) inflater.inflate(R.layout.item_category, categoryBar, false);
            chip.setText(category);
            chip.setSelected(category.equals(selectedCategory));
            chip.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    selectedCategory = category;
                    for (int i = 0; i < categoryBar.getChildCount(); i++) {
                        View child = categoryBar.getChildAt(i);
                        child.setSelected(child == v);
                    }
                    filter();
                }
            });
            categoryBar.addView(chip);
        }
    }

    /** Tanlangan kategoriya va qidiruv matni bo'yicha saralaydi. */
    private void filter() {
        String query = normalize(searchInput.getText().toString().trim());
        List<Dish> result = new ArrayList<>();
        for (Dish d : MenuData.all()) {
            boolean categoryOk = selectedCategory.equals(MenuData.ALL)
                    || d.category.equals(selectedCategory);
            if (categoryOk && normalize(d.name).contains(query)) {
                result.add(d);
            }
        }
        adapter.setItems(result);
    }

    /** Katta-kichik harf va turli tutuq belgilarini bir xil qiladi. */
    private static String normalize(String text) {
        return text.toLowerCase(Locale.ROOT)
                .replace('\u2018', '\'')
                .replace('\u2019', '\'')
                .replace('\u02BB', '\'')
                .replace('`', '\'');
    }

    private void updateCartButton() {
        int count = Cart.totalCount(this);
        if (count == 0) {
            cartButton.setText(R.string.cart_empty_button);
        } else {
            cartButton.setText(getString(R.string.cart_button, count,
                    Format.price(Cart.totalPrice(this))));
        }
    }

    private void showMessage(String message) {
        if (toast != null) {
            toast.cancel();
        }
        toast = Toast.makeText(this, message, Toast.LENGTH_SHORT);
        toast.show();
    }
}
