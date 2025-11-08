package com.linkgo.domain;

public interface AuthRepository {
    interface Callback {
        void onSuccess(String token);
        void onError(String message);
    }
    void login(String email, String password, Callback cb);
}
