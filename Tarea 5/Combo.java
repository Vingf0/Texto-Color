package com.example.funciones;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;

public class Combo extends Activity {

    //FLORES ORTUÑO IRVING :)
    Spinner comboNC;
    EditText et1;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.vista);

        comboNC = findViewById(R.id.comboopciones);
        et1 = findViewById(R.id.textocambio);

        String colores[] = {"Rojo", "Verde", "Azul"};

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                colores
        );

        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        comboNC.setAdapter(adapter);

        comboNC.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {

            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                String colorSeleccionado = parent.getItemAtPosition(position).toString();

                switch (colorSeleccionado) {
                    case "Rojo":
                        et1.setTextColor(Color.RED);
                        break;

                    case "Verde":
                        et1.setTextColor(Color.GREEN);
                        break;

                    case "Azul":
                        et1.setTextColor(Color.BLUE);
                        break;
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });
    }
}