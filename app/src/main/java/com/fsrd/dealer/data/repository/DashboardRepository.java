package com.fsrd.dealer.data.repository;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.fsrd.dealer.data.local.dao.DealerCropDao;
import com.fsrd.dealer.data.local.dao.ProvinceDao;
import com.fsrd.dealer.data.local.entity.DealerCropEntity;
import com.fsrd.dealer.data.local.entity.ProvinceEntity;
import com.fsrd.dealer.data.model.Result;
import com.fsrd.dealer.data.remote.api.ApiService;
import com.fsrd.dealer.data.remote.model.BaseApiModel;
import com.fsrd.dealer.data.remote.model.GetDash.GetDashboardData;

import java.util.List;

import javax.inject.Inject;
import javax.inject.Singleton;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

@Singleton
public class DashboardRepository {

    private final ApiService apiService;
    private final DealerCropDao dealerCropDao;
    private final ProvinceDao provinceDao;

    @Inject
    public DashboardRepository(ApiService apiService, DealerCropDao dealerCropDao, ProvinceDao provinceDao) {
        this.apiService = apiService;
        this.dealerCropDao = dealerCropDao;
        this.provinceDao = provinceDao;
    }

    public LiveData<Result<GetDashboardData>> getDashboardData(String accessToken) {
        MutableLiveData<Result<GetDashboardData>> result = new MutableLiveData<>();
        
        Call<BaseApiModel<GetDashboardData>> call = apiService.getDashboardData("Bearer " + accessToken);
        
        call.enqueue(new Callback<BaseApiModel<GetDashboardData>>() {
            @Override
            public void onResponse(@NonNull Call<BaseApiModel<GetDashboardData>> call, @NonNull Response<BaseApiModel<GetDashboardData>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    boolean status = response.body().getData().getSuccess();
                    if (status) {
                        GetDashboardData dashboardData = response.body().getData().getData();
                        if (dashboardData != null) {
                            // Save to local database
                            saveDealerCrops(dashboardData.getDealerCrops());
                            result.setValue(Result.success(dashboardData));
                        } else {
                            result.setValue(Result.error("No Data Found Server!"));
                        }
                    } else {
                        result.setValue(Result.error(response.message()));
                    }
                } else {
                    String errorMsg = getErrorMessage(response.code());
                    result.setValue(Result.error(errorMsg));
                }
            }

            @Override
            public void onFailure(@NonNull Call<BaseApiModel<GetDashboardData>> call, @NonNull Throwable t) {
                result.setValue(Result.error(t.getMessage()));
            }
        });
        
        return result;
    }

    public LiveData<Result<List<ProvinceEntity>>> getProvinces(String accessToken) {
        MutableLiveData<Result<List<ProvinceEntity>>> result = new MutableLiveData<>();
        
        Call<BaseApiModel<List<ProvinceEntity>>> call = apiService.getProvinces("Bearer " + accessToken);
        
        call.enqueue(new Callback<BaseApiModel<List<ProvinceEntity>>>() {
            @Override
            public void onResponse(@NonNull Call<BaseApiModel<List<ProvinceEntity>>> call, @NonNull Response<BaseApiModel<List<ProvinceEntity>>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    boolean status = response.body().getData().getSuccess();
                    if (status) {
                        List<ProvinceEntity> provinces = response.body().getData().getData();
                        if (provinces != null) {
                            // Save to local database
                            provinceDao.clearAndInsert(provinces);
                            result.setValue(Result.success(provinces));
                        } else {
                            result.setValue(Result.error("No Data Found Server!"));
                        }
                    } else {
                        result.setValue(Result.error("Internal server error!"));
                    }
                } else {
                    String errorMsg = getErrorMessage(response.code());
                    result.setValue(Result.error(errorMsg));
                }
            }

            @Override
            public void onFailure(@NonNull Call<BaseApiModel<List<ProvinceEntity>>> call, @NonNull Throwable t) {
                result.setValue(Result.error(t.getMessage()));
            }
        });
        
        return result;
    }

    public LiveData<List<DealerCropEntity>> getLocalDealerCrops() {
        // In a real app, this would return LiveData from Room
        // For now, returning a simple LiveData wrapper
        MutableLiveData<List<DealerCropEntity>> liveData = new MutableLiveData<>();
        liveData.setValue(dealerCropDao.getAllDealerCrops());
        return liveData;
    }

    public LiveData<List<ProvinceEntity>> getLocalProvinces() {
        MutableLiveData<List<ProvinceEntity>> liveData = new MutableLiveData<>();
        liveData.setValue(provinceDao.getAllProvinces());
        return liveData;
    }

    private void saveDealerCrops(List<DealerCropEntity> dealerCrops) {
        if (dealerCrops != null) {
            dealerCropDao.clearAndInsert(dealerCrops);
        }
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
