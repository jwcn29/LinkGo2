package com.linkgo.presentation.feature.ride_detail;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.linkgo.R;

public class RideDetailFragment extends Fragment {

    private TextView tvRideId, tvOrigin, tvDestination, tvDriver, tvVehicle, tvFare, tvEta;
    private com.google.android.material.chip.Chip chipStatus;
    private TextInputEditText etNote;
    private MaterialButton btnCancel, btnComplete;
    private ProgressBar progress;

    private RideDetailViewModel vm;
    private String rideId;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_ride_detail, container, false);
        initViews(v);
        readArgs();
        setupViewModel();
        setupListeners();
        vm.loadRide(rideId);
        return v;
    }

    private void initViews(@NonNull View v) {
        tvRideId     = v.findViewById(R.id.tvRideId);
        chipStatus   = v.findViewById(R.id.chipStatus);
        tvOrigin     = v.findViewById(R.id.tvOrigin);
        tvDestination= v.findViewById(R.id.tvDestination);
        tvDriver     = v.findViewById(R.id.tvDriver);
        tvVehicle    = v.findViewById(R.id.tvVehicle);
        tvFare       = v.findViewById(R.id.tvFare);
        tvEta        = v.findViewById(R.id.tvEta);
        etNote       = v.findViewById(R.id.etNote);
        btnCancel    = v.findViewById(R.id.btnCancelRide);
        btnComplete  = v.findViewById(R.id.btnCompleteRide);
        progress     = v.findViewById(R.id.progressRideDetail);
    }

    private void readArgs() {
        Bundle args = getArguments();
        rideId = args != null ? args.getString("rideId", "") : "";
        tvRideId.setText(getString(R.string.ride_detail_title) + " " + rideId);
    }

    private void setupViewModel() {
        vm = new ViewModelProvider(this).get(RideDetailViewModel.class);

        vm.getUi().observe(getViewLifecycleOwner(), ui -> {
            if (ui == null) return;

            chipStatus.setText(ui.statusLabel);
            tvOrigin.setText("Origen: " + ui.origin);
            tvDestination.setText("Destino: " + ui.destination);
            tvDriver.setText(getString(R.string.ride_driver_label) + ": " + ui.driver);
            tvVehicle.setText(getString(R.string.ride_vehicle_label) + ": " + ui.vehicle);
            tvFare.setText(getString(R.string.ride_fare_label) + ": " + ui.fare);
            tvEta.setText(ui.eta);
            etNote.setText(ui.note);

            // Habilitar/deshabilitar botones según estado
            btnCancel.setEnabled(ui.cancelEnabled);
            btnComplete.setEnabled(ui.completeEnabled);

            toggleLoading(ui.loading);
        });
    }

    private void setupListeners() {
        btnCancel.setOnClickListener(v -> {
            toggleLoading(true);
            vm.cancelRide(rideId);
        });

        btnComplete.setOnClickListener(v -> {
            toggleLoading(true);
            vm.completeRide(rideId);
        });
    }

    private void toggleLoading(boolean loading) {
        progress.setVisibility(loading ? View.VISIBLE : View.GONE);
        btnCancel.setEnabled(!loading && btnCancel.isEnabled());
        btnComplete.setEnabled(!loading && btnComplete.isEnabled());
    }
}
