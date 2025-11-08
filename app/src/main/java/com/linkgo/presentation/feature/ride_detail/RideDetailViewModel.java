package com.linkgo.presentation.feature.ride_detail;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

/** VM mockeada; conecta a tu repositorio cuando esté listo */
public class RideDetailViewModel extends ViewModel {

    public static class Ui {
        public final boolean loading;
        public final String statusLabel;
        public final String origin;
        public final String destination;
        public final String driver;
        public final String vehicle;
        public final String fare;
        public final String eta;
        public final String note;
        public final boolean cancelEnabled;
        public final boolean completeEnabled;

        public Ui(boolean loading, String statusLabel, String origin, String destination,
                  String driver, String vehicle, String fare, String eta, String note,
                  boolean cancelEnabled, boolean completeEnabled) {
            this.loading = loading;
            this.statusLabel = statusLabel;
            this.origin = origin;
            this.destination = destination;
            this.driver = driver;
            this.vehicle = vehicle;
            this.fare = fare;
            this.eta = eta;
            this.note = note;
            this.cancelEnabled = cancelEnabled;
            this.completeEnabled = completeEnabled;
        }

        public Ui withLoading(boolean l) {
            return new Ui(l, statusLabel, origin, destination, driver, vehicle, fare, eta, note, cancelEnabled, completeEnabled);
        }
        public Ui withStatus(String statusLabel, boolean cancelEnabled, boolean completeEnabled) {
            return new Ui(loading, statusLabel, origin, destination, driver, vehicle, fare, eta, note, cancelEnabled, completeEnabled);
        }
    }

    private final MutableLiveData<Ui> ui = new MutableLiveData<>();
    public LiveData<Ui> getUi() { return ui; }

    public void loadRide(String rideId) {
        // Simulación de carga
        ui.setValue(new Ui(true, "En curso", "Plaza de Armas", "UPN",
                "Juan Pérez (4.8★)", "Toyota Yaris - ABC-123", "S/ 9.50", "ETA: 6 min",
                "Estoy con mochila negra", true, true));

        new Thread(() -> {
            try {
                Thread.sleep(700);
                ui.postValue(new Ui(false, "En curso", "Plaza de Armas", "UPN",
                        "Juan Pérez (4.8★)", "Toyota Yaris - ABC-123", "S/ 9.50", "ETA: 6 min",
                        "Estoy con mochila negra", true, true));
            } catch (Exception e) {
                ui.postValue(new Ui(false, "En curso", "—", "—", "—", "—", "—", "—", "", false, false));
            }
        }).start();
    }

    public void cancelRide(String rideId) {
        Ui current = ui.getValue();
        if (current == null) return;
        ui.setValue(current.withLoading(true));
        new Thread(() -> {
            try {
                Thread.sleep(600);
                ui.postValue(new Ui(false, "Cancelado", current.origin, current.destination,
                        current.driver, current.vehicle, current.fare, current.eta, current.note,
                        false, false));
            } catch (Exception e) {
                ui.postValue(current.withLoading(false));
            }
        }).start();
    }

    public void completeRide(String rideId) {
        Ui current = ui.getValue();
        if (current == null) return;
        ui.setValue(current.withLoading(true));
        new Thread(() -> {
            try {
                Thread.sleep(600);
                ui.postValue(new Ui(false, "Completado", current.origin, current.destination,
                        current.driver, current.vehicle, current.fare, current.eta, current.note,
                        false, false));
            } catch (Exception e) {
                ui.postValue(current.withLoading(false));
            }
        }).start();
    }
}
