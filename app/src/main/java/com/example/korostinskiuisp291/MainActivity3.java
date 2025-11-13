// app/src/main/java/com/example/plumbercallapp/Main3Activity.java
package com.example.korostinskiuisp291;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.List;

public class Main3Activity extends AppCompatActivity {

    private ListView listView;
    private com.example.plumbercallapp.DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main3);

        listView = findViewById(R.id.listView);
        dbHelper = new com.example.plumbercallapp.DatabaseHelper(this);

        loadOrders();
    }

    private void loadOrders() {
        List<com.example.plumbercallapp.Order> orders = dbHelper.getAllOrders();
        ArrayAdapter<com.example.plumbercallapp.Order> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, orders);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, view, position, id) -> {
            com.example.plumbercallapp.Order order = (com.example.plumbercallapp.Order) parent.getItemAtPosition(position);
            Intent intent = new Intent(Main3Activity.this, Main4Activity.class);
            intent.putExtra("ORDER_ID", order.getId());
            startActivity(intent);
        });
    }
}