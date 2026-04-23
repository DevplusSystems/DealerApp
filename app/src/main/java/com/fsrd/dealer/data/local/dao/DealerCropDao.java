package com.fsrd.dealer.data.local.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Transaction;

import com.fsrd.dealer.data.local.entity.DealerCropEntity;

import java.util.List;

@Dao
public interface DealerCropDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertAll(List<DealerCropEntity> dealerCrops);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(DealerCropEntity dealerCrop);

    @Query("SELECT * FROM dealer_crops")
    List<DealerCropEntity> getAllDealerCrops();

    @Query("DELETE FROM dealer_crops")
    void clearTable();

    @Transaction
    default void clearAndInsert(List<DealerCropEntity> dealerCrops) {
        clearTable();
        insertAll(dealerCrops);
    }
}
