package com.linkgo.presentation.feature.home;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textview.MaterialTextView;
import com.linkgo.R;
import com.linkgo.core.util.Prefs;

public class HomeFragment extends Fragment {

    private MaterialTextView tvVoiceBanner;
    private MaterialTextView tvWelcome;
    private MaterialButton btnRequestRide;
    private View progressBar;
    private View emptyState;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);
        initViews(view);
        setupListeners();
        updateBanner();
        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        updateBanner(); // Refresca el banner al volver desde ajustes
    }

    private void initViews(View v) {
        tvVoiceBanner = v.findViewById(R.id.tv_voice_banner);
        tvWelcome = v.findViewById(R.id.tvWelcome);
        btnRequestRide = v.findViewById(R.id.btnRequestRide);
        progressBar = v.findViewById(R.id.progressHome);
        emptyState = v.findViewById(R.id.tvEmptyState);
    }

    private void setupListeners() {
        btnRequestRide.setOnClickListener(v -> {
            // Navega a la pantalla de solicitud de viaje
            androidx.navigation.fragment.NavHostFragment.findNavController(this)
                    .navigate(R.id.action_homeFragment_to_requestRideFragment);
        });
    }

    /** Actualiza la visibilidad del banner de voz **/
    private void updateBanner() {
        boolean voiceEnabled = Prefs.isVoiceEnabled(requireContext());
        tvVoiceBanner.setVisibility(voiceEnabled ? View.VISIBLE : View.GONE);
    }

    /** Simula carga inicial o actualización visual **/
    private void showLoading(boolean loading) {
        progressBar.setVisibility(loading ? View.VISIBLE : View.GONE);
        emptyState.setVisibility(loading ? View.GONE : View.VISIBLE);
    }
}
