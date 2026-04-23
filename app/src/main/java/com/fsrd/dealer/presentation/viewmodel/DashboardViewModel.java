package com.fsrd.dealer.presentation.viewmodel;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.fsrd.dealer.data.local.entity.DealerCropEntity;
import com.fsrd.dealer.data.local.entity.ProvinceEntity;
import com.fsrd.dealer.data.model.Result;
import com.fsrd.dealer.data.repository.DashboardRepository;
import com.fsrd.dealer.data.remote.model.GetDash.GetDashboardData;

import java.util.List;

import javax.inject.Inject;

import dagger.hilt.android.lifecycle.HiltViewModel;

@HiltViewModel
public class DashboardViewModel extends ViewModel {

    private final DashboardRepository dashboardRepository;
    private final MutableLiveData<Result<GetDashboardData>> dashboardDataResult = new MutableLiveData<>();
    private final MutableLiveData<Result<List<ProvinceEntity>>> provincesResult = new MutableLiveData<>();
    private final MutableLiveData<Boolean> isLoading = new MutableLiveData<>(false);

    @Inject
    public DashboardViewModel(DashboardRepository dashboardRepository) {
        this.dashboardRepository = dashboardRepository;
    }

    public LiveData<Result<GetDashboardData>> getDashboardDataResult() {
        return dashboardDataResult;
    }

    public LiveData<Result<List<ProvinceEntity>>> getProvincesResult() {
        return provincesResult;
    }

    public LiveData<Boolean> getIsLoading() {
        return isLoading;
    }

    public LiveData<List<DealerCropEntity>> getLocalDealerCrops() {
        return dashboardRepository.getLocalDealerCrops();
    }

    public LiveData<List<ProvinceEntity>> getLocalProvinces() {
        return dashboardRepository.getLocalProvinces();
    }

    public void fetchDashboardData(String accessToken) {
        isLoading.setValue(true);
        LiveData<Result<GetDashboardData>> result = dashboardRepository.getDashboardData(accessToken);
        result.observeForever(data -> {
            isLoading.setValue(false);
            dashboardDataResult.setValue(data);
        });
    }

    public void fetchProvinces(String accessToken) {
        isLoading.setValue(true);
        LiveData<Result<List<ProvinceEntity>>> result = dashboardRepository.getProvinces(accessToken);
        result.observeForever(data -> {
            isLoading.setValue(false);
            provincesResult.setValue(data);
        });
    }
}
