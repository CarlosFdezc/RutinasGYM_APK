package com.example.rutinagym;

import android.os.Bundle;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import android.widget.TextView;

public class MostrarActivity extends AppCompatActivity{

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.mostrar_rutinas_layout);

        // Recupera los ejercicios aleatorios del Intent
        String ejerciciosAleatorios = getIntent().getStringExtra("ejerciciosAleatorios");

        TextView textView = findViewById(R.id.tvEjercicioMostrado);
        textView.setText(ejerciciosAleatorios);
    }
}