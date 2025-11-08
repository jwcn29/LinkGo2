package com.linkgo.presentation.feature.auth;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavDirections;
import androidx.navigation.fragment.NavHostFragment;

import com.google.android.material.snackbar.Snackbar;
import com.linkgo.core.session.SessionManager;
import com.linkgo.data.FakeAuthRepository;
import com.linkgo.databinding.FragmentLoginBinding;
import com.linkgo.domain.AuthRepository;

import java.util.regex.Pattern;

public class LoginFragment extends Fragment {

    private FragmentLoginBinding binding;
    private AuthRepository authRepository;
    private SessionManager session;

    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentLoginBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        authRepository = new FakeAuthRepository(); // luego reemplazas por Retrofit
        session = new SessionManager(requireContext());

        // IME action "Done" en password ejecuta login
        binding.etPassword.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_DONE) {
                attemptLogin();
                return true;
            }
            return false;
        });

        binding.btnLogin.setOnClickListener(v -> attemptLogin());
        binding.tvForgot.setOnClickListener(v ->
                Snackbar.make(binding.getRoot(), "Función recuperar contraseña (pendiente)", Snackbar.LENGTH_SHORT).show()
        );
    }

    private void attemptLogin() {
        String email = getText(binding.etEmail);
        String pass = getText(binding.etPassword);

        // Validación
        if (!EMAIL_PATTERN.matcher(email).matches()) {
            binding.tilEmail.setError("Correo inválido");
            return;
        } else {
            binding.tilEmail.setError(null);
        }

        if (TextUtils.isEmpty(pass) || pass.length() < 6) {
            binding.tilPassword.setError("Mínimo 6 caracteres");
            return;
        } else {
            binding.tilPassword.setError(null);
        }

        setLoading(true);

        authRepository.login(email, pass, new AuthRepository.Callback() {
            @Override public void onSuccess(String token) {
                setLoading(false);
                if (binding.cbRemember.isChecked()) {
                    session.saveToken(token);
                }
                // ✅ Navegación segura con Safe Args
                NavDirections action = LoginFragmentDirections.actionLoginFragmentToHomeFragment();
                NavHostFragment.findNavController(LoginFragment.this).navigate(action);
            }

            @Override public void onError(String message) {
                setLoading(false);
                Snackbar.make(binding.getRoot(), message, Snackbar.LENGTH_LONG).show();
            }
        });
    }

    private void setLoading(boolean loading) {
        binding.progress.setVisibility(loading ? View.VISIBLE : View.GONE);
        binding.btnLogin.setEnabled(!loading);
        binding.etEmail.setEnabled(!loading);
        binding.etPassword.setEnabled(!loading);
        binding.cbRemember.setEnabled(!loading);
    }

    private String getText(@NonNull com.google.android.material.textfield.TextInputEditText edit) {
        return edit.getText() == null ? "" : edit.getText().toString().trim();
    }

    @Override public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
