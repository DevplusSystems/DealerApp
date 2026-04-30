package com.fsrd.dealer.data.repository;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.fsrd.dealer.data.model.Result;
import com.fsrd.dealer.data.remote.dto.LoginRequest;
import com.fsrd.dealer.data.remote.api.ApiService;
import com.fsrd.dealer.data.remote.model.BaseApiModel;
import com.fsrd.dealer.data.remote.model.Userdata;

import javax.inject.Inject;
import javax.inject.Singleton;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

@Singleton
public class AuthRepository {

    private final ApiService apiService;

    @Inject
    public AuthRepository(ApiService apiService) {
        this.apiService = apiService;
    }

    public LiveData<Result<String>> login(String username, String password) {
        MutableLiveData<Result<String>> result = new MutableLiveData<>();
        
        LoginRequest request = new LoginRequest(username, password);
        Call<BaseApiModel<Userdata>> call = apiService.login(request);
        
        call.enqueue(new Callback<BaseApiModel<Userdata>>() {
            @Override
            public void onResponse(@NonNull Call<BaseApiModel<Userdata>> call, @NonNull Response<BaseApiModel<Userdata>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    boolean status = response.body().getData().getSuccess();
                    if (status && response.body().getData().getData() != null) {
                        String accessToken = response.body().getData().getData().getAccessToken();
                        result.setValue(Result.success(accessToken));
                    } else {
                        result.setValue(Result.error("User unauthorized please login again!"));
                    }
                } else {
                    String errorMsg = getErrorMessage(response.code());
                    if (response.errorBody() != null) {
                        try {
                            String errorBody = response.errorBody().string();
                            android.util.Log.e("AuthRepository", "Error response: " + errorBody);
                        } catch (Exception e) {
                            android.util.Log.e("AuthRepository", "Error reading error body", e);
                        }
                    }
                    result.setValue(Result.error(errorMsg));
                }
            }

            @Override
            public void onFailure(@NonNull Call<BaseApiModel<Userdata>> call, @NonNull Throwable t) {
                result.setValue(Result.error(t.getMessage()));
            }
        });
        
        return result;
    }

    private String getErrorMessage(int code) {
        switch (code) {
            case 401:
                return "Your session is expired please login again!";
            case 500:
                return "Internal server error!";
            default:
                return "An error occurred";
        }
    }
}
