package com.linkgo.presentation.feature.profile;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.fragment.NavHostFragment;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.linkgo.R;

public class ProfileFragment extends Fragment {

    private TextInputEditText etName, etEmail, etPhone;
    private MaterialButton btnSave, btnLogout;
    private ProgressBar progress;
    private ProfileViewModel vm;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_profile, container, false);
        initViews(v);
        setupViewModel();
        setupListeners();
        return v;
    }

    private void initViews(View v) {
        etName = v.findViewById(R.id.etName);
        etEmail = v.findViewById(R.id.etEmail);
        etPhone = v.findViewById(R.id.etPhone);
        btnSave = v.findViewById(R.id.btnSaveProfile);
        btnLogout = v.findViewById(R.id.btnLogout);
        progress = v.findViewById(R.id.progressProfile);
    }

    private void setupViewModel() {
        vm = new ViewModelProvider(this).get(ProfileViewModel.class);
        vm.getUser().observe(getViewLifecycleOwner(), user -> {
            if (user != null) {
                etName.setText(user.getName());
                etEmail.setText(user.getEmail());
                etPhone.setText(user.getPhone());
            }
        });

        vm.getState().observe(getViewLifecycleOwner(), state -> {
            switch (state) {
                case LOADING:
                    toggleLoading(true);
                    break;
                case SUCCESS:
                    toggleLoading(false);
                    break;
                case ERROR:
                    toggleLoading(false);
                    break;
                default:
                    toggleLoading(false);
            }
        });

        vm.loadProfile();
    }

    private void setupListeners() {
        btnSave.setOnClickListener(v -> {
            vm.updateProfile(
                    etName.getText().toString().trim(),
                    etPhone.getText().toString().trim()
            );
        });

        btnLogout.setOnClickListener(v -> {
            vm.logout();
            NavHostFragment.findNavController(this)
                    .navigate(R.id.action_global_to_loginFragment);
        });
    }

    private void toggleLoading(boolean loading) {
        progress.setVisibility(loading ? View.VISIBLE : View.GONE);
        etName.setEnabled(!loading);
        etPhone.setEnabled(!loading);
        btnSave.setEnabled(!loading);
        btnLogout.setEnabled(!loading);
    }
}
