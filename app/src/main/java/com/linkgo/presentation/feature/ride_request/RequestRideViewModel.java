package com.linkgo.presentation.feature.ride_request;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

/** VM simple con cálculos mockeados; conecta a tu UseCase/Repository cuando esté listo. */
public class RequestRideViewModel extends ViewModel {

    public static class UiState {
        private final String fare;
        private final String eta;
        private final boolean loading;

        public UiState(String fare, String eta, boolean loading) {
            this.fare = fare;
            this.eta = eta;
            this.loading = loading;
        }
        public String getFare() { return fare; }
        public String getEta() { return eta; }
        public boolean isLoading() { return loading; }
    }

    private final MutableLiveData<UiState> ui = new MutableLiveData<>(new UiState("—", "—", false));
    public LiveData<UiState> getUi() { return ui; }

    public void calculateEstimates(String origin, String destination, boolean economy) {
        // Simula cálculo rápido (p. ej. distancia * tarifa)
        String baseFare = economy ? "S/ 8.50" : "S/ 12.90";
        String eta = "ETA: " + (economy ? "6" : "5") + " min";
        ui.setValue(new UiState(baseFare, eta, false));
    }

    public interface RideCreated {
        void onCreated(@NonNull String rideId);
    }
    public interface RideError {
        void onError(@NonNull String msg);
    }

    public void createRide(String origin, String destination, String note, boolean economy,
                           RideCreated onCreated, RideError onError) {
        // Simula una llamada de red
        ui.setValue(new UiState(currentFare(), currentEta(), true));
        new Thread(() -> {
            try {
                Thread.sleep(900);
                // Generamos un ID mock (conecta a tu repo real)
                String rideId = "RG-" + System.currentTimeMillis();
                ui.postValue(new UiState(currentFare(), currentEta(), false));
                onCreated.onCreated(rideId);
            } catch (Exception e) {
                ui.postValue(new UiState(currentFare(), currentEta(), false));
                onError.onError("error");
            }
        }).start();
    }

    private String currentFare() {
        UiState s = ui.getValue();
        return s != null ? s.getFare() : "—";
    }
    private String currentEta() {
        UiState s = ui.getValue();
        return s != null ? s.getEta() : "—";
    }
}
