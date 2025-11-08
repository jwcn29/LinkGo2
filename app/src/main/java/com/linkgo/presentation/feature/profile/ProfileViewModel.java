package com.linkgo.presentation.feature.profile;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class ProfileViewModel extends ViewModel {

    public enum State { IDLE, LOADING, SUCCESS, ERROR }

    private final MutableLiveData<UserProfile> user = new MutableLiveData<>();
    private final MutableLiveData<State> state = new MutableLiveData<>(State.IDLE);

    public LiveData<UserProfile> getUser() { return user; }
    public LiveData<State> getState() { return state; }

    public void loadProfile() {
        state.setValue(State.LOADING);
        new Thread(() -> {
            try {
                Thread.sleep(600);
                user.postValue(new UserProfile("Wilmer Novoa", "wilmer@linkgo.com", "+51 987654321"));
                state.postValue(State.SUCCESS);
            } catch (Exception e) {
                state.postValue(State.ERROR);
            }
        }).start();
    }

    public void updateProfile(String name, String phone) {
        state.setValue(State.LOADING);
        new Thread(() -> {
            try {
                Thread.sleep(500);
                UserProfile current = user.getValue();
                if (current != null) {
                    current.setName(name);
                    current.setPhone(phone);
                    user.postValue(current);
                }
                state.postValue(State.SUCCESS);
            } catch (Exception e) {
                state.postValue(State.ERROR);
            }
        }).start();
    }

    public void logout() {
        // Aquí puedes limpiar SharedPreferences o FirebaseAuth.signOut()
        user.postValue(null);
    }
}
