package com.example.rutinagym;

import android.app.Application;

public class RutinaApp extends Application {
    private Repository repository;
    @Override
    public void onCreate() {
        super.onCreate();
        this.repository=new RutinasGimnasioRepository();
    }

    public Repository getRepository() {
        return repository;
    }
}
