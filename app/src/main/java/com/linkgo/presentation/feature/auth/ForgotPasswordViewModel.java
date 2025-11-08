package com.linkgo.presentation.feature.auth;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class ForgotPasswordViewModel extends ViewModel {

    public enum State { IDLE, LOADING, SUCCESS, ERROR }

    private final MutableLiveData<State> state = new MutableLiveData<>(State.IDLE);
    public LiveData<State> getState() { return state; }

    public void sendReset(String email) {
        state.setValue(State.LOADING);

        // TODO: Reemplaza este hilo por tu caso de uso real, por ejemplo:
        // resetPasswordUseCase.invoke(email)
        new Thread(() -> {
            try {
                // Simulación de llamada exitosa
                Thread.sleep(800);
                state.postValue(State.SUCCESS);
            } catch (Exception e) {
                state.postValue(State.ERROR);
            }
        }).start();
    }
}
