package com.example.dialogslab;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private Button button1;
    private Button button2;
    private Button button3;
    private Button buttonTest;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        button1 = findViewById(R.id.button1);
        button2 = findViewById(R.id.button2);
        button3 = findViewById(R.id.button3);
        buttonTest = findViewById(R.id.buttonTest);

        button1.setOnClickListener(v -> {
            Toast toast = Toast.makeText(MainActivity.this, "Кнопка номер 1 нажата", Toast.LENGTH_SHORT);
            toast.show();
        });

        button2.setOnClickListener(v -> {
            Toast toast = Toast.makeText(MainActivity.this, "Кнопка номер 2 нажата", Toast.LENGTH_LONG);
            toast.show();
        });

        button3.setOnClickListener(v -> {
            CustomDialogFragment dialog = new CustomDialogFragment();
            dialog.show(getSupportFragmentManager(), "custom");
        });

        buttonTest.setOnClickListener(v -> {
            TestDialogFragment testDialog = new TestDialogFragment();
            testDialog.show(getSupportFragmentManager(),"test");
        });
    }
}