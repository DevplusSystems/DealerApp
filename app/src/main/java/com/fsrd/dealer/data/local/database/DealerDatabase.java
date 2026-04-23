package com.fsrd.dealer.data.local.database;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;

import com.fsrd.dealer.data.local.converter.CityConverter;
import com.fsrd.dealer.data.local.converter.DealerCropVarietyConverter;
import com.fsrd.dealer.data.local.converter.DistrictConverter;
import com.fsrd.dealer.data.local.dao.DealerCropDao;
import com.fsrd.dealer.data.local.dao.ProvinceDao;
import com.fsrd.dealer.data.local.dao.UserAddressDao;
import com.fsrd.dealer.data.local.entity.CityEntity;
import com.fsrd.dealer.data.local.entity.DealerCropEntity;
import com.fsrd.dealer.data.local.entity.DealerCropVarietyEntity;
import com.fsrd.dealer.data.local.entity.DistrictEntity;
import com.fsrd.dealer.data.local.entity.ProvinceEntity;
import com.fsrd.dealer.data.local.entity.UserAddressEntity;

@Database(
    entities = {
        DealerCropEntity.class,
        ProvinceEntity.class,
        DistrictEntity.class,
        CityEntity.class,
        DealerCropVarietyEntity.class,
        UserAddressEntity.class
    },
    version = 1,
    exportSchema = false
)
@TypeConverters({
    CityConverter.class,
    DealerCropVarietyConverter.class,
    DistrictConverter.class
})
public abstract class DealerDatabase extends RoomDatabase {

    private static DealerDatabase INSTANCE;

    public abstract DealerCropDao dealerCropDao();
    public abstract ProvinceDao provinceDao();
    public abstract UserAddressDao userAddressDao();

    public static synchronized DealerDatabase getInstance(Context context) {
        if (INSTANCE == null) {
            INSTANCE = Room.databaseBuilder(
                    context.getApplicationContext(),
                    DealerDatabase.class,
                    "dealer_database"
            )
            .fallbackToDestructiveMigration()
            .build();
        }
        return INSTANCE;
    }

    public static void destroyInstance() {
        INSTANCE = null;
    }
}
