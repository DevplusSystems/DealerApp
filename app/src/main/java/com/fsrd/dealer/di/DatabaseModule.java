package com.fsrd.dealer.di;

import android.content.Context;

import androidx.room.Room;

import com.fsrd.dealer.data.local.database.DealerDatabase;
import com.fsrd.dealer.data.local.dao.DealerCropDao;
import com.fsrd.dealer.data.local.dao.ProvinceDao;
import com.fsrd.dealer.data.local.dao.UserAddressDao;

import javax.inject.Singleton;

import dagger.Module;
import dagger.Provides;
import dagger.hilt.InstallIn;
import dagger.hilt.android.qualifiers.ApplicationContext;
import dagger.hilt.components.SingletonComponent;

@Module
@InstallIn(SingletonComponent.class)
public class DatabaseModule {

    @Provides
    @Singleton
    public DealerDatabase provideDatabase(@ApplicationContext Context context) {
        return Room.databaseBuilder(
                context.getApplicationContext(),
                DealerDatabase.class,
                "dealer_database"
        )
        .fallbackToDestructiveMigration()
        .build();
    }

    @Provides
    public DealerCropDao provideDealerCropDao(DealerDatabase database) {
        return database.dealerCropDao();
    }

    @Provides
    public ProvinceDao provideProvinceDao(DealerDatabase database) {
        return database.provinceDao();
    }

    @Provides
    public UserAddressDao provideUserAddressDao(DealerDatabase database) {
        return database.userAddressDao();
    }
}
