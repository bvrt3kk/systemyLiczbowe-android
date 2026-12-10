package com.example.systemyliczbowe;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.lang.reflect.Array;

public class MainActivity extends AppCompatActivity {

    Button button0, button1, button2, button3, button4, button5, button6, button7, button8, button9, buttonA, buttonB, buttonC, buttonD, buttonE, buttonF, buttonOblicz, buttonWyczysc;
    Spinner spinnerZ, spinnerNa;
    EditText wpisanaLiczba;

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

        button0 = findViewById(R.id.button0);
        button1 = findViewById(R.id.button1);
        button2 = findViewById(R.id.button2);
        button3 = findViewById(R.id.button3);
        button4 = findViewById(R.id.button4);
        button5 = findViewById(R.id.button5);
        button6 = findViewById(R.id.button6);
        button7 = findViewById(R.id.button7);
        button8 = findViewById(R.id.button8);
        button9 = findViewById(R.id.button9);
        buttonA = findViewById(R.id.buttonA);
        buttonB = findViewById(R.id.buttonB);
        buttonC = findViewById(R.id.buttonC);
        buttonD = findViewById(R.id.buttonD);
        buttonE = findViewById(R.id.buttonE);
        buttonF = findViewById(R.id.buttonF);
        buttonOblicz = findViewById(R.id.buttonOblicz);
        buttonWyczysc = findViewById(R.id.buttonWyczysc);
        wpisanaLiczba = findViewById(R.id.editTextText);

        button0.setEnabled(false);
        button1.setEnabled(false);
        button2.setEnabled(false);
        button3.setEnabled(false);
        button4.setEnabled(false);
        button5.setEnabled(false);
        button6.setEnabled(false);
        button7.setEnabled(false);
        button8.setEnabled(false);
        button9.setEnabled(false);
        buttonA.setEnabled(false);
        buttonB.setEnabled(false);
        buttonC.setEnabled(false);
        buttonD.setEnabled(false);
        buttonE.setEnabled(false);
        buttonF.setEnabled(false);

        spinnerZ = findViewById(R.id.spinner);
        spinnerNa = findViewById(R.id.spinner2);

        button0.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                wpisanaLiczba.setText(wpisanaLiczba.getText().toString() + "0");
            }
        });

        button1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                wpisanaLiczba.setText(wpisanaLiczba.getText().toString() + "1");
            }
        });

        button2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                wpisanaLiczba.setText(wpisanaLiczba.getText().toString() + "2");
            }
        });

        button3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                wpisanaLiczba.setText(wpisanaLiczba.getText().toString() + "3");
            }
        });

        button4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                wpisanaLiczba.setText(wpisanaLiczba.getText().toString() + "4");
            }
        });

        button5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                wpisanaLiczba.setText(wpisanaLiczba.getText().toString() + "5");
            }
        });

        button6.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                wpisanaLiczba.setText(wpisanaLiczba.getText().toString() + "6");
            }
        });

        button7.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                wpisanaLiczba.setText(wpisanaLiczba.getText().toString() + "7");
            }
        });

        button8.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                wpisanaLiczba.setText(wpisanaLiczba.getText().toString() + "8");
            }
        });
        button9.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                wpisanaLiczba.setText(wpisanaLiczba.getText().toString() + "9");
            }
        });
        buttonA.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                wpisanaLiczba.setText(wpisanaLiczba.getText().toString() + "A");
            }
        });
        buttonB.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                wpisanaLiczba.setText(wpisanaLiczba.getText().toString() + "B");
            }
        });

        buttonC.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                wpisanaLiczba.setText(wpisanaLiczba.getText().toString() + "C");
            }
        });

        buttonD.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                wpisanaLiczba.setText(wpisanaLiczba.getText().toString() + "D");
            }
        });

        buttonE.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                wpisanaLiczba.setText(wpisanaLiczba.getText().toString() + "E");
            }
        });

        buttonF.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                wpisanaLiczba.setText(wpisanaLiczba.getText().toString() + "F");
            }
        });


        spinnerZ.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener()
        {
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id)
            {
                String selectedItem = parent.getItemAtPosition(position).toString();
                    switch (selectedItem) {
                        case "2":
                            button0.setEnabled(true);
                            button1.setEnabled(true);
                            break;

                        case "8":
                            button0.setEnabled(true);
                            button1.setEnabled(true);
                            button2.setEnabled(true);
                            button3.setEnabled(true);
                            button4.setEnabled(true);
                            button5.setEnabled(true);
                            button6.setEnabled(true);
                            button7.setEnabled(true);
                            button8.setEnabled(true);
                            break;

                        case "10":
                            button0.setEnabled(true);
                            button1.setEnabled(true);
                            button2.setEnabled(true);
                            button3.setEnabled(true);
                            button4.setEnabled(true);
                            button5.setEnabled(true);
                            button6.setEnabled(true);
                            button7.setEnabled(true);
                            button8.setEnabled(true);
                            button9.setEnabled(true);
                            break;

                        case "16":
                            button0.setEnabled(true);
                            button1.setEnabled(true);
                            button2.setEnabled(true);
                            button3.setEnabled(true);
                            button4.setEnabled(true);
                            button5.setEnabled(true);
                            button6.setEnabled(true);
                            button7.setEnabled(true);
                            button8.setEnabled(true);
                            button9.setEnabled(true);
                            buttonA.setEnabled(true);
                            buttonB.setEnabled(true);
                            buttonC.setEnabled(true);
                            buttonD.setEnabled(true);
                            buttonE.setEnabled(true);
                            buttonF.setEnabled(true);
                            break;
                    }
            }
            public void onNothingSelected(AdapterView<?> parent)
            {

            }
        });

        buttonOblicz.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                int systemZ = Integer.parseInt(spinnerZ.getSelectedItem().toString());
                int systemNa = Integer.parseInt(spinnerNa.getSelectedItem().toString());

                String wynik = "";

                int liczbaDziesietna = Kalkulator.przeliczNaSystemDziesietny(wpisanaLiczba.getText().toString(), systemZ);
                wynik = Kalkulator.przeliczZSystemuDziesietnego(liczbaDziesietna, systemNa);

                wpisanaLiczba.setText(wynik);
            }
        });

        buttonWyczysc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                wpisanaLiczba.setText("");
            }
        });
    }
}