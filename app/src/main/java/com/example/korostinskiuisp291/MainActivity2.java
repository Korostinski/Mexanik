package com.example.korostinskiuisp291;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class Main2Activity extends AppCompatActivity {

    private EditText etName, etAddress, etProblem;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        etName = findViewById(R.id.etName);
        etAddress = findViewById(R.id.etAddress);
        etProblem = findViewById(R.id.etProblem);


        Button btnSubmit = findViewById(R.id.btnSubmit);
        btnSubmit.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            String address = etAddress.getText().toString().trim();
            String problem = etProblem.getText().toString().trim();

            if (name.isEmpty() || address.isEmpty() || problem.isEmpty()) {
                Toast.makeText(this, "Заполните все поля", Toast.LENGTH_SHORT).show();
                return;
            }

            com.example.plumbercallapp.Order order = new  (name, address, problem)
            long id = Order(order);
            if (id != -1) {
                Toast.makeText(this, "✅ Заказ №" + id + " сохранён!", Toast.LENGTH_SHORT).show();
                finish(); // Возврат на главный экран
            } else {
                Toast.makeText(this, "❌ Ошибка сохранения", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private long Order(com.example.plumbercallapp.Order order) {
    }
}