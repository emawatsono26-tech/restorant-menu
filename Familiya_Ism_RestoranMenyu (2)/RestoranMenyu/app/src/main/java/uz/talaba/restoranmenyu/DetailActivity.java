package uz.talaba.restoranmenyu;


import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

/** Taom haqida batafsil ma'lumot va miqdor tanlash. */
public class DetailActivity extends Activity {

    public static final String EXTRA_DISH_ID = "dish_id";
    private static final String KEY_QUANTITY = "quantity";

    private Dish dish;
    private int quantity = 1;
    private TextView quantityText;
    private Button addButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        dish = MenuData.findById(getIntent().getIntExtra(EXTRA_DISH_ID, -1));
        if (dish == null) {
            finish();
            return;
        }
        setContentView(R.layout.activity_detail);

        if (savedInstanceState != null) {
            quantity = savedInstanceState.getInt(KEY_QUANTITY, 1);
        }

        ((ImageView) findViewById(R.id.detailImage)).setImageResource(dish.imageRes);
        ((TextView) findViewById(R.id.detailName)).setText(dish.name);
        ((TextView) findViewById(R.id.detailCategory)).setText(dish.category);
        ((TextView) findViewById(R.id.detailDescription)).setText(dish.description);
        ((TextView) findViewById(R.id.detailPrice)).setText(Format.price(dish.price));
        quantityText = (TextView) findViewById(R.id.quantityText);
        addButton = (Button) findViewById(R.id.addButton);

        findViewById(R.id.backButton).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
        findViewById(R.id.minusButton).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (quantity > 1) {
                    quantity--;
                    update();
                }
            }
        });
        findViewById(R.id.plusButton).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (quantity < Cart.MAX_QUANTITY) {
                    quantity++;
                    update();
                }
            }
        });
        addButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Cart.add(DetailActivity.this, dish.id, quantity);
                Toast.makeText(DetailActivity.this,
                        getString(R.string.added_to_cart, dish.name), Toast.LENGTH_SHORT).show();
                finish();
            }
        });
        update();
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt(KEY_QUANTITY, quantity);
    }

    private void update() {
        quantityText.setText(String.valueOf(quantity));
        addButton.setText(getString(R.string.add_with_price, Format.price(dish.price * quantity)));
    }
}
