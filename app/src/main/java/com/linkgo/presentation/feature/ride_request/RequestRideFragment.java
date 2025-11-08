package com.linkgo.presentation.feature.ride_request;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Patterns;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.fragment.NavHostFragment;

import com.google.android.material.materialswitch.MaterialSwitch;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.linkgo.R;

public class RequestRideFragment extends Fragment {

    private TextInputLayout tilOrigin, tilDestination, tilNote;
    private TextInputEditText etOrigin, etDestination, etNote;
    private TextView tvFare, tvEta;
    private MaterialSwitch swEconomy;
    private View btnConfirm;
    private ProgressBar progress;

    private RequestRideViewModel vm;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_request_ride, container, false);
        initViews(v);
        setupViewModel();
        setupListeners();
        return v;
    }

    private void initViews(View v) {
        tilOrigin = v.findViewById(R.id.tilOrigin);
        tilDestination = v.findViewById(R.id.tilDestination);
        tilNote = v.findViewById(R.id.tilNote);

        etOrigin = v.findViewById(R.id.etOrigin);
        etDestination = v.findViewById(R.id.etDestination);
        etNote = v.findViewById(R.id.etNote);

        tvFare = v.findViewById(R.id.tvFare);
        tvEta = v.findViewById(R.id.tvEta);

        swEconomy = v.findViewById(R.id.swEconomy);
        btnConfirm = v.findViewById(R.id.btnConfirmRide);
        progress = v.findViewById(R.id.progressRequest);
    }

    private void setupViewModel() {
        vm = new ViewModelProvider(this).get(RequestRideViewModel.class);

        vm.getUi().observe(getViewLifecycleOwner(), ui -> {
            if (ui == null) return;
            tvFare.setText(ui.getFare());
            tvEta.setText(ui.getEta());
            toggleLoading(ui.isLoading());
        });

        // Calcula estimaciones iniciales (si hay campos precargados)
        recalcEstimates();
    }

    private void setupListeners() {
        // Recalcular cuando cambie alguno
        View.OnFocusChangeListener recalc = (view, hasFocus) -> {
            if (!hasFocus) recalcEstimates();
        };
        etOrigin.setOnFocusChangeListener(recalc);
        etDestination.setOnFocusChangeListener(recalc);
        swEconomy.setOnCheckedChangeListener((b, checked) -> recalcEstimates());

        btnConfirm.setOnClickListener(v -> {
            clearErrors();
            String origin = textOf(etOrigin);
            String destination = textOf(etDestination);
            String note = textOf(etNote);
            boolean economy = swEconomy.isChecked();

            if (!validate(origin, destination)) return;

            toggleLoading(true);
            vm.createRide(origin, destination, note, economy, rideId -> {
                toggleLoading(false);
                // Navegar al detalle con rideId
                Bundle args = new Bundle();
                args.putString("rideId", rideId);
                NavHostFragment.findNavController(this)
                        .navigate(R.id.action_requestRideFragment_to_rideDetailFragment, args);
            }, error -> {
                toggleLoading(false);
                tilDestination.setError(getString(R.string.error_generic));
            });
        });
    }

    private void recalcEstimates() {
        String origin = textOf(etOrigin);
        String destination = textOf(etDestination);
        boolean economy = swEconomy.isChecked();
        vm.calculateEstimates(origin, destination, economy);
    }

    private String textOf(@Nullable TextInputEditText et) {
        return et != null && et.getText() != null ? et.getText().toString().trim() : "";
    }

    private void clearErrors() {
        tilOrigin.setError(null);
        tilDestination.setError(null);
    }

    private boolean validate(String origin, String destination) {
        boolean ok = true;
        if (TextUtils.isEmpty(origin)) {
            tilOrigin.setError(getString(R.string.error_required));
            ok = false;
        }
        if (TextUtils.isEmpty(destination)) {
            tilDestination.setError(getString(R.string.error_required));
            ok = false;
        }
        return ok;
    }

    private void toggleLoading(boolean loading) {
        progress.setVisibility(loading ? View.VISIBLE : View.GONE);
        btnConfirm.setEnabled(!loading);
        etOrigin.setEnabled(!loading);
        etDestination.setEnabled(!loading);
        etNote.setEnabled(!loading);
        swEconomy.setEnabled(!loading);
    }
}
