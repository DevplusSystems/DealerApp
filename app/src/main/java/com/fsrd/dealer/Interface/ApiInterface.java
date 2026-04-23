package com.fsrd.dealer.Interface;

import com.google.gson.JsonObject;
import com.fsrd.dealer.Model.BaseModel.BaseApiModel;
import com.fsrd.dealer.Model.CartItem;
import com.fsrd.dealer.Model.GetDash.DealerCropSubCategory;
import com.fsrd.dealer.Model.GetDash.GetDashboardData;
import com.fsrd.dealer.Model.GetDash.HistoryPayLoad;
import com.fsrd.dealer.Model.GetDash.Province;
import com.fsrd.dealer.Model.SeedInventory.AddSaleRecord;
import com.fsrd.dealer.Model.SeedInventory.SaleHistoryRecord;
import com.fsrd.dealer.Model.Userlogin.Userdata;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Query;

public interface ApiInterface {

    @Headers("Content-Type: application/json")
    @POST("auth/DealerLogin")
    Call<BaseApiModel<Userdata>>getUser(@Body JsonObject jsonBody);
    @Headers("Content-Type: application/json")
    @GET("Dealer/GetProvinceList")
    Call<BaseApiModel<List<Province>>>getprov(@Header("Authorization") String auth);
    @Headers("Content-Type: application/json")
    @GET("Dealer/GetDealerDashboard")
    Call<BaseApiModel<GetDashboardData>>getdashdata(@Header("Authorization") String auth);
    @Headers("Content-Type: application/json")
    @GET("Dealer/GetCropDetails")
    Call<BaseApiModel<List<DealerCropSubCategory>>>getCatitem(@Header("Authorization") String auth, @Query("cropId") Integer cropId);
    @Headers("Content-Type: application/json")
    @GET("Dealer/GetCropVarietySearch")
    Call<BaseApiModel<List<CartItem>>>getProditem(@Header("Authorization") String auth, @Query("name") String name);
    @Headers("Content-Type: application/json")
    @POST("Dealer/AddSaleRecord")
    Call<BaseApiModel>addsales(@Header("Authorization") String auth,
                               @Body AddSaleRecord addSaleRecord);

    @Headers("Content-Type: application/json")
    @POST("Dealer/GetAllSaleRecordByProc")
    Call<BaseApiModel<SaleHistoryRecord>>getsales(@Header("Authorization") String auth,@Body HistoryPayLoad historyPayLoad);
}

