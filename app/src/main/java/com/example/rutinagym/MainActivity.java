package com.example.rutinagym;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

import android.os.Bundle;
import android.view.View;
import android.content.Intent;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Spinner spinner = findViewById(R.id.spinner);

        // Crea un ArrayAdapter usando un array de strings predeterminado y un layout simple de spinner
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
                R.array.gruposMusculares, android.R.layout.simple_spinner_item);

        // Especifica el layout a usar cuando la lista de opciones aparece
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

        // Aplica el adaptador al spinner
        spinner.setAdapter(adapter);

        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                // Comprueba si el elemento seleccionado no es el primer elemento
                // ya que el primer elemento es "Seleccione grupo muscular:"
                if(position != 0){
                    // Crea un Intent para iniciar SecondActivity
                    Intent intent = new Intent(MainActivity.this, GeneradorRutinas.class);

                    // Puedes agregar datos extras al Intent si quieres pasar información a SecondActivity
                    // Por ejemplo, puedes pasar el elemento seleccionado del Spinner
                    intent.putExtra("selectedItem", parent.getItemAtPosition(position).toString());

                    // Inicia SecondActivity
                    startActivity(intent);
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                // No necesitas hacer nada aquí
            }
        });
    }
}