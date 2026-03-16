package com.example.rutinagym;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;

import java.util.List;

public class ViewMod extends AndroidViewModel {
    private Repository repository;
    public ViewMod(@NonNull Application application) {
        super(application);
        RutinaApp app = getApplication();

        this.repository = app.getRepository();
    }

}
