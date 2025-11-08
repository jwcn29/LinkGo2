package com.linkgo.presentation.feature.driver_inbox;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.util.ArrayList;
import java.util.List;

/** ViewModel simple; reemplaza mock por tu repositorio real cuando lo tengas. */
public class DriverInboxViewModel extends ViewModel {

    private final MutableLiveData<List<DriverRide>> rides = new MutableLiveData<>(new ArrayList<>());

    public LiveData<List<DriverRide>> getRides() {
        return rides;
    }

    /** Carga simulada; conecta a tu UseCase/Repository cuando esté listo. */
    public void loadRides() {
        new Thread(() -> {
            try {
                Thread.sleep(900);
                List<DriverRide> fake = new ArrayList<>();
                fake.add(new DriverRide("Viaje #123", "Plaza de Armas → Real Plaza", "10:30 AM", "ASIGNADO"));
                fake.add(new DriverRide("Viaje #124", "Av. Hoyos Rubio → UPN", "11:15 AM", "EN ESPERA"));
                rides.postValue(fake);
            } catch (Exception e) {
                rides.postValue(new ArrayList<>());
            }
        }).start();
    }
}
