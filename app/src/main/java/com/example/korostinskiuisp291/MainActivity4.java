// app/src/main/java/com/example/plumbercallapp/Main4Activity.java
package com.example.korostinskiuisp291;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class Main4Activity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main4);

        int orderId = getIntent().getIntExtra("ORDER_ID", -1);
        if (orderId == -1) {
            finish();
            return;
        }

        com.example.plumbercallapp.DatabaseHelper dbHelper = new com.example.plumbercallapp.DatabaseHelper(this);
        com.example.plumbercallapp.Order order = dbHelper.getOrderById(orderId);

        if (order != null) {
            ((TextView) findViewById(R.id.tvName)).setText("Имя: " + order.getName());
            ((TextView) findViewById(R.id.tvAddress)).setText("Адрес: " + order.getAddress());
            ((TextView) findViewById(R.id.tvProblem)).setText("Проблема: " + order.getProblem());
        }
    }
}