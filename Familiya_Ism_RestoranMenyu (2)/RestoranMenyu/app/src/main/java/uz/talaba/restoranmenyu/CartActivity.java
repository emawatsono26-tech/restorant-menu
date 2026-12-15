package uz.talaba.restoranmenyu;


import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/** Savat: miqdorni o'zgartirish va buyurtma berish. */
public class CartActivity extends Activity {

    private LinearLayout itemsContainer;
    private TextView totalText;
    private TextView emptyText;
    private EditText tableInput;
    private Button orderButton;
    private View clearButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        itemsContainer = (LinearLayout) findViewById(R.id.cartItems);
        totalText = (TextView) findViewById(R.id.totalText);
        emptyText = (TextView) findViewById(R.id.emptyText);
        tableInput = (EditText) findViewById(R.id.tableInput);
        orderButton = (Button) findViewById(R.id.orderButton);
        clearButton = findViewById(R.id.clearButton);

        findViewById(R.id.backButton).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
        clearButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Cart.clear(CartActivity.this);
                render();
            }
        });
        orderButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                order();
            }
        });
        render();
    }

    /** Savatdagi qatorlarni qaytadan chizadi. */
    private void render() {
        itemsContainer.removeAllViews();
        LayoutInflater inflater = LayoutInflater.from(this);

        for (final Dish dish : MenuData.all()) {
            final int quantity = Cart.getQuantity(this, dish.id);
            if (quantity == 0) {
                continue;
            }
            View row = inflater.inflate(R.layout.item_cart, itemsContainer, false);
            ((ImageView) row.findViewById(R.id.cartImage)).setImageResource(dish.imageRes);
            ((TextView) row.findViewById(R.id.cartName)).setText(dish.name);
            ((TextView) row.findViewById(R.id.cartPrice))
                    .setText(Format.price(dish.price * quantity));
            ((TextView) row.findViewById(R.id.quantityText)).setText(String.valueOf(quantity));

            row.findViewById(R.id.minusButton).setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Cart.setQuantity(CartActivity.this, dish.id, quantity - 1);
                    render();
                }
            });
            row.findViewById(R.id.plusButton).setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Cart.setQuantity(CartActivity.this, dish.id, quantity + 1);
                    render();
                }
            });
            itemsContainer.addView(row);
        }

        boolean empty = Cart.totalCount(this) == 0;
        emptyText.setVisibility(empty ? View.VISIBLE : View.GONE);
        clearButton.setVisibility(empty ? View.INVISIBLE : View.VISIBLE);
        orderButton.setEnabled(!empty);
        orderButton.setAlpha(empty ? 0.5f : 1f);
        totalText.setText(getString(R.string.total, Format.price(Cart.totalPrice(this))));
    }

    private void order() {
        String table = tableInput.getText().toString().trim();
        if (table.isEmpty() || Integer.parseInt(table) == 0) {
            tableInput.setError(getString(R.string.table_error));
            tableInput.requestFocus();
            return;
        }
        String message = getString(R.string.order_message,
                Integer.parseInt(table), Format.price(Cart.totalPrice(this)));
        Cart.clear(this);
        render();

        new AlertDialog.Builder(this)
                .setTitle(R.string.order_title)
                .setMessage(message)
                .setCancelable(false)
                .setPositiveButton(R.string.ok, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        finish();
                    }
                })
                .show();
    }
}
