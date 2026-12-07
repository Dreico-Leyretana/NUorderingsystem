package com.leyretana.nuorderingsystem;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class shareorder extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_shareorder);

        String orderItems = getIntent().getStringExtra(OrderSummary.EXTRA_ORDER_ITEMS);
        int totalAmount = getIntent().getIntExtra(OrderSummary.EXTRA_TOTAL_AMOUNT, 0);
        String customer = getIntent().getStringExtra(OrderSummary.EXTRA_CUSTOMER);
        String shareText = buildShareText(orderItems, totalAmount, customer);

        Button chooseApp = findViewById(R.id.optionChooseApp);
        Button messages = findViewById(R.id.optionMessages);
        Button email = findViewById(R.id.optionEmail);
        Button otherApps = findViewById(R.id.optionOtherApps);

        chooseApp.setOnClickListener(view -> shareWithChooser(shareText));
        otherApps.setOnClickListener(view -> shareWithChooser(shareText));
        messages.setOnClickListener(view -> {
            Intent intent = new Intent(Intent.ACTION_SENDTO, Uri.parse("smsto:"));
            intent.putExtra("sms_body", shareText);
            startActivity(intent);
        });
        email.setOnClickListener(view -> {
            Intent intent = new Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:"));
            intent.putExtra(Intent.EXTRA_SUBJECT, "NU Ordering System order");
            intent.putExtra(Intent.EXTRA_TEXT, shareText);
            startActivity(Intent.createChooser(intent, "Send order by email"));
        });
    }

    private String buildShareText(String orderItems, int totalAmount, String customer) {
        StringBuilder message = new StringBuilder("Order summary");
        if (customer != null && !customer.isEmpty()) {
            message.append("\nCustomer: ").append(customer);
        }
        if (orderItems != null && !orderItems.isEmpty()) {
            message.append("\n\n").append(orderItems);
        }
        message.append("\n\nTotal: ₱").append(totalAmount);
        return message.toString();
    }

    private void shareWithChooser(String shareText) {
        Intent sendIntent = new Intent(Intent.ACTION_SEND);
        sendIntent.setType("text/plain");
        sendIntent.putExtra(Intent.EXTRA_TEXT, shareText);
        startActivity(Intent.createChooser(sendIntent, "Share order"));
    }
}