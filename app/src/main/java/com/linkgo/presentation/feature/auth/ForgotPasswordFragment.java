package com.linkgo.presentation.feature.auth;

import android.os.Bundle;
import android.util.Patterns;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.fragment.NavHostFragment;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.linkgo.R;

public class ForgotPasswordFragment extends Fragment {

    private TextInputLayout tilEmail;
    private TextInputEditText etEmail;
    private MaterialButton btnSend;
    private ProgressBar progress;
    private TextView tvBack;

    private ForgotPasswordViewModel vm;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_forgot_password, container, false);
        initViews(v);
        setupViewModel();
        setupListeners();
        return v;
    }

    private void initViews(View v) {
        tilEmail = v.findViewById(R.id.tilEmailForgot);
        etEmail  = v.findViewById(R.id.etEmailForgot);
        btnSend  = v.findViewById(R.id.btnSendReset);
        progress = v.findViewById(R.id.progressForgot);
        tvBack   = v.findViewById(R.id.tvBackToLogin);
    }

    private void setupViewModel() {
        vm = new ViewModelProvider(this).get(ForgotPasswordViewModel.class);
        vm.getState().observe(getViewLifecycleOwner(), state -> {
            switch (state) {
                case LOADING:
                    toggleLoading(true);
                    break;
                case SUCCESS:
                    toggleLoading(false);
                    Toast.makeText(requireContext(), getString(R.string.forgot_email_sent), Toast.LENGTH_LONG).show();
                    // Regresar al login
                    NavHostFragment.findNavController(this)
                            .navigate(R.id.action_forgotPasswordFragment_to_loginFragment);
                    break;
                case ERROR:
                    toggleLoading(false);
                    tilEmail.setError(getString(R.string.error_generic));
                    break;
                case IDLE:
                default:
                    toggleLoading(false);
            }
        });
    }

    private void setupListeners() {
        btnSend.setOnClickListener(v -> {
            tilEmail.setError(null);
            String email = etEmail.getText() != null ? etEmail.getText().toString().trim() : "";
            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                tilEmail.setError(getString(R.string.error_email));
                return;
            }
            vm.sendReset(email);
        });

        tvBack.setOnClickListener(v ->
                NavHostFragment.findNavController(this)
                        .navigate(R.id.action_forgotPasswordFragment_to_loginFragment)
        );
    }

    private void toggleLoading(boolean loading) {
        progress.setVisibility(loading ? View.VISIBLE : View.GONE);
        btnSend.setEnabled(!loading);
        etEmail.setEnabled(!loading);
    }
}
