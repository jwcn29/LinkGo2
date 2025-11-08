package com.linkgo.presentation.feature.settings;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.material.materialswitch.MaterialSwitch;
import com.linkgo.R;
import com.linkgo.core.util.Prefs;

public class SettingsFragment extends Fragment {

    private MaterialSwitch switchVoiceMode;
    private TextView tvStatus;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_settings, container, false);
        switchVoiceMode = v.findViewById(R.id.switchVoiceMode);
        tvStatus = v.findViewById(R.id.tv_mode_status);
        initState();
        setupListeners();
        return v;
    }

    private void initState() {
        boolean enabled = Prefs.isVoiceEnabled(requireContext());
        switchVoiceMode.setChecked(enabled);
        updateStatus(enabled);
    }

    private void setupListeners() {
        switchVoiceMode.setOnCheckedChangeListener((button, isChecked) -> {
            Prefs.setVoiceEnabled(requireContext(), isChecked);
            updateStatus(isChecked);
        });
    }

    private void updateStatus(boolean enabled) {
        tvStatus.setText(enabled
                ? getString(R.string.settings_voice_status_on)
                : getString(R.string.settings_voice_status_off));
    }
}
