package com.fsrd.dealer.presentation.viewmodel;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.fsrd.dealer.data.model.Result;
import com.fsrd.dealer.data.repository.AuthRepository;

import javax.inject.Inject;

import dagger.hilt.android.lifecycle.HiltViewModel;

@HiltViewModel
public class SignInViewModel extends ViewModel {

    private final AuthRepository authRepository;
    private final MutableLiveData<Result<String>> loginResult = new MutableLiveData<>();
    private final MutableLiveData<Boolean> isLoading = new MutableLiveData<>(false);

    @Inject
    public SignInViewModel(AuthRepository authRepository) {
        this.authRepository = authRepository;
    }

    public LiveData<Result<String>> getLoginResult() {
        return loginResult;
    }

    public LiveData<Boolean> getIsLoading() {
        return isLoading;
    }

    public void login(String username, String password) {
        if (username == null || username.trim().isEmpty()) {
            loginResult.setValue(Result.error("Email cannot be empty"));
            return;
        }

        if (password == null || password.trim().isEmpty()) {
            loginResult.setValue(Result.error("Password cannot be empty"));
            return;
        }

        isLoading.setValue(true);
        LiveData<Result<String>> result = authRepository.login(username.trim(), password.trim());
        result.observeForever(data -> {
            isLoading.setValue(false);
            loginResult.setValue(data);
        });
    }
}
