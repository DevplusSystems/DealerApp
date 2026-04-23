package com.fsrd.dealer.di;

import com.fsrd.dealer.data.repository.AuthRepository;
import com.fsrd.dealer.data.repository.DashboardRepository;
import com.fsrd.dealer.data.remote.api.ApiService;
import com.fsrd.dealer.data.local.dao.DealerCropDao;
import com.fsrd.dealer.data.local.dao.ProvinceDao;

import javax.inject.Singleton;

import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.hilt.InstallIn;
import dagger.hilt.components.SingletonComponent;

@Module
@InstallIn(SingletonComponent.class)
public class RepositoryModule {

    @Provides
    @Singleton
    public AuthRepository provideAuthRepository(ApiService apiService) {
        return new AuthRepository(apiService);
    }

    @Provides
    @Singleton
    public DashboardRepository provideDashboardRepository(
            ApiService apiService,
            DealerCropDao dealerCropDao,
            ProvinceDao provinceDao
    ) {
        return new DashboardRepository(apiService, dealerCropDao, provinceDao);
    }
}
