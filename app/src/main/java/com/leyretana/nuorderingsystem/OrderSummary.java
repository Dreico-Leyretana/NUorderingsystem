package com.leyretana.nuorderingsystem;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import java.util.Locale;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class OrderSummary extends AppCompatActivity {

    public static final String EXTRA_ORDER_ITEMS = "extra_order_items";
    public static final String EXTRA_TOTAL_AMOUNT = "extra_total_amount";
    public static final String EXTRA_CUSTOMER = "extra_customer";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_order_summary);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        String orderItems = getIntent().getStringExtra(EXTRA_ORDER_ITEMS);
        String customer = getIntent().getStringExtra(EXTRA_CUSTOMER);
        int totalAmount = getIntent().getIntExtra(EXTRA_TOTAL_AMOUNT, 0);

        TextView tvOrderItem = findViewById(R.id.tvOrderItem);
        TextView tvOrderPrice = findViewById(R.id.tvOrderPrice);
        TextView tvOrderCustomer = findViewById(R.id.tvOrderCustomer);

        if (orderItems != null && !orderItems.isEmpty()) {
            tvOrderItem.setText(orderItems);
        }
        tvOrderPrice.setText(String.format(
                Locale.getDefault(),
                "Total: ₱%.2f",
                (double) totalAmount
        ));
        if (customer != null && !customer.isEmpty()) {
            tvOrderCustomer.setText(getString(R.string.customer_label, customer));
        }

        Button btnShareOrder = findViewById(R.id.btnShareOrder);
        btnShareOrder.setOnClickListener(view -> {
            Intent shareScreenIntent = new Intent(OrderSummary.this, shareorder.class);
            shareScreenIntent.putExtra(EXTRA_ORDER_ITEMS, orderItems);
            shareScreenIntent.putExtra(EXTRA_TOTAL_AMOUNT, totalAmount);
            shareScreenIntent.putExtra(EXTRA_CUSTOMER, customer);
            startActivity(shareScreenIntent);
        });
    }
}