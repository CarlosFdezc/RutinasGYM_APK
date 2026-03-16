package com.example.rutinagym;

import android.os.Bundle;
import android.content.Intent;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import java.util.List;

public class GeneradorRutinas extends AppCompatActivity {

    private RutinasGimnasioRepository rutinasGimnasio;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.generador_rutinas_layout);

        rutinasGimnasio = new RutinasGimnasioRepository();

        // Recupera el elemento seleccionado del Intent
        final String selectedItem = getIntent().getStringExtra("selectedItem");

        Button botonRutinaRand = findViewById(R.id.botonRutinaRand);
        botonRutinaRand.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Obtiene los 6 ejercicios aleatorios
                List<Ejercicio> ejerciciosAleatorios = rutinasGimnasio.obtenerEjerciciosAleatorios(Integer.parseInt(selectedItem));

                // Convierte la lista de ejercicios en una cadena para pasarla a través del Intent
                StringBuilder ejerciciosAleatoriosStr = new StringBuilder();
                for (Ejercicio ejercicio : ejerciciosAleatorios) {
                    ejerciciosAleatoriosStr.append(ejercicio.getNombre()).append(", ");
                }

                Intent intent = new Intent(GeneradorRutinas.this, MostrarActivity.class);
                intent.putExtra("selectedItem", selectedItem);
                intent.putExtra("ejerciciosAleatorios", ejerciciosAleatoriosStr.toString());
                startActivity(intent);
            }
        });
    }

    // Esta es una función ficticia. Deberías implementarla según tus necesidades.
    private String generarEjerciciosAleatorios(String selectedItem) {
        // Genera y devuelve 6 ejercicios aleatorios para el item seleccionado
        return "Ejercicio 1, Ejercicio 2, Ejercicio 3, Ejercicio 4, Ejercicio 5, Ejercicio 6";
    }
}