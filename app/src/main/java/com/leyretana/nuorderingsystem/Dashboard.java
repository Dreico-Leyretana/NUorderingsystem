package com.leyretana.nuorderingsystem;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class Dashboard extends AppCompatActivity {

    public static final String EXTRA_USERNAME = "extra_username";

    private int burgerQty = 0;
    private int friesQty = 0;
    private int icedTeaQty = 0;
    private int chickenQty = 0;

    private static final int PRICE_BURGER = 65;
    private static final int PRICE_FRIES = 45;
    private static final int PRICE_ICED_TEA = 35;
    private static final int PRICE_CHICKEN = 75;

    private TextView tvBurgerQty, tvFriesQty, tvIcedTeaQty, tvChickenQty;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        TextView tvWelcomeUser = findViewById(R.id.tvWelcomeUser);
        tvBurgerQty = findViewById(R.id.tvBurgerQty);
        tvFriesQty = findViewById(R.id.tvFriesQty);
        tvIcedTeaQty = findViewById(R.id.tvIcedTeaQty);
        tvChickenQty = findViewById(R.id.tvChickenQty);

        Button btnBurgerMinus = findViewById(R.id.btnBurgerMinus);
        Button btnBurgerPlus = findViewById(R.id.btnBurgerPlus);
        Button btnFriesMinus = findViewById(R.id.btnFriesMinus);
        Button btnFriesPlus = findViewById(R.id.btnFriesPlus);
        Button btnIcedTeaMinus = findViewById(R.id.btnIcedTeaMinus);
        Button btnIcedTeaPlus = findViewById(R.id.btnIcedTeaPlus);
        Button btnChickenMinus = findViewById(R.id.btnChickenMinus);
        Button btnChickenPlus = findViewById(R.id.btnChickenPlus);

        Button btnViewOrder = findViewById(R.id.btnViewOrder);
        Button btnLogout = findViewById(R.id.btnLogout);

        String username = getIntent().getStringExtra(EXTRA_USERNAME);
        if (username == null || username.trim().isEmpty()) {
            username = "User";
        }

        tvWelcomeUser.setText(getString(R.string.welcome_greeting, username));

        // Burger listeners
        btnBurgerPlus.setOnClickListener(v -> {
            burgerQty++;
            tvBurgerQty.setText(String.valueOf(burgerQty));
        });

        btnBurgerMinus.setOnClickListener(v -> {
            if (burgerQty > 0) {
                burgerQty--;
                tvBurgerQty.setText(String.valueOf(burgerQty));
            }
        });

        // Fries listeners
        btnFriesPlus.setOnClickListener(v -> {
            friesQty++;
            tvFriesQty.setText(String.valueOf(friesQty));
        });
        btnFriesMinus.setOnClickListener(v -> {
            if (friesQty > 0) {
                friesQty--;
                tvFriesQty.setText(String.valueOf(friesQty));
            }
        });

        // Iced Tea listeners
        btnIcedTeaPlus.setOnClickListener(v -> {
            icedTeaQty++;
            tvIcedTeaQty.setText(String.valueOf(icedTeaQty));
        });
        btnIcedTeaMinus.setOnClickListener(v -> {
            if (icedTeaQty > 0) {
                icedTeaQty--;
                tvIcedTeaQty.setText(String.valueOf(icedTeaQty));
            }
        });

        // Chicken listeners
        btnChickenPlus.setOnClickListener(v -> {
            chickenQty++;
            tvChickenQty.setText(String.valueOf(chickenQty));
        });
        btnChickenMinus.setOnClickListener(v -> {
            if (chickenQty > 0) {
                chickenQty--;
                tvChickenQty.setText(String.valueOf(chickenQty));
            }
        });

        // View Order Button
        btnViewOrder.setOnClickListener(v -> showOrderSummaryDialog());

        // Logout Button
        btnLogout.setOnClickListener(v -> {
            Toast.makeText(this, "Logged out successfully", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(Dashboard.this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });
    }

    private void showOrderSummaryDialog() {
        if (burgerQty == 0 && friesQty == 0 && icedTeaQty == 0 && chickenQty == 0) {
            Toast.makeText(this, "Your cart is empty. Please select items to order.", Toast.LENGTH_SHORT).show();
            return;
        }

        StringBuilder summary = new StringBuilder();
        int totalAmount = 0;

        if (burgerQty > 0) {
            int subtotal = burgerQty * PRICE_BURGER;
            totalAmount += subtotal;
            summary.append("• Burger x").append(burgerQty).append(" = ₱").append(subtotal).append("\n");
        }
        if (friesQty > 0) {
            int subtotal = friesQty * PRICE_FRIES;
            totalAmount += subtotal;
            summary.append("• Fries x").append(friesQty).append(" = ₱").append(subtotal).append("\n");
        }
        if (icedTeaQty > 0) {
            int subtotal = icedTeaQty * PRICE_ICED_TEA;
            totalAmount += subtotal;
            summary.append("• Iced Tea x").append(icedTeaQty).append(" = ₱").append(subtotal).append("\n");
        }
        if (chickenQty > 0) {
            int subtotal = chickenQty * PRICE_CHICKEN;
            totalAmount += subtotal;
            summary.append("• Chicken x").append(chickenQty).append(" = ₱").append(subtotal).append("\n");
        }

        summary.append("\nTotal Amount: ₱").append(totalAmount);

        final int finalTotal = totalAmount;
        new AlertDialog.Builder(this)
                .setTitle("Order Summary")
                .setMessage(summary.toString())
                .setPositiveButton("Confirm Order", (dialog, which) -> {
                    Toast.makeText(this, "Order placed successfully! Total: ₱" + finalTotal, Toast.LENGTH_LONG).show();
                    burgerQty = 0;
                    friesQty = 0;
                    icedTeaQty = 0;
                    chickenQty = 0;
                    tvBurgerQty.setText("0");
                    tvFriesQty.setText("0");
                    tvIcedTeaQty.setText("0");
                    tvChickenQty.setText("0");
                })
                .setNegativeButton("Close", null)
                .show();
    }
}