package com.example.rutinagym;

public class Ejercicio {
    int id;
    String nombre;
    String enfoque;
    int repeticiones;
    int series;
    int descanso; // en segundos
    int grupo;
    String descripcion;


    public Ejercicio(int id, String nombre, String enfoque, int repeticiones, int series, int descanso,int grupo,String descripcion) {
        this.id = id;
        this.nombre = nombre;
        this.enfoque = enfoque;
        this.repeticiones = repeticiones;
        this.series = series;
        this.descanso = descanso;
        this.grupo = grupo;
        this.descripcion = descripcion;

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEnfoque() {
        return enfoque;
    }

    public void setEnfoque(String enfoque) {
        this.enfoque = enfoque;
    }

    public int getRepeticiones() {
        return repeticiones;
    }

    public void setRepeticiones(int repeticiones) {
        this.repeticiones = repeticiones;
    }

    public int getSeries() {
        return series;
    }

    public void setSeries(int series) {
        this.series = series;
    }

    public int getDescanso() {
        return descanso;
    }

    public void setDescanso(int descanso) {
        this.descanso = descanso;
    }
}

