package com.fsrd.dealer.data.remote.api;

import com.fsrd.dealer.data.remote.dto.LoginRequest;
import com.fsrd.dealer.data.remote.model.BaseApiModel;
import com.fsrd.dealer.data.remote.model.GetDash.GetDashboardData;
import com.fsrd.dealer.data.remote.model.Userdata;
import com.fsrd.dealer.data.local.entity.ProvinceEntity;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;

public interface ApiService {

    @POST("login")
    Call<BaseApiModel<Userdata>> login(@Body LoginRequest request);

    @GET("dashboard")
    Call<BaseApiModel<GetDashboardData>> getDashboardData(@Header("Authorization") String authorization);

    @GET("provinces")
    Call<BaseApiModel<List<ProvinceEntity>>> getProvinces(@Header("Authorization") String authorization);
}
