package com.fsrd.dealer.data.local.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Transaction;

import com.fsrd.dealer.data.local.entity.ProvinceEntity;

import java.util.List;

@Dao
public interface ProvinceDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertAll(List<ProvinceEntity> provinces);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(ProvinceEntity province);

    @Query("SELECT * FROM provinces")
    List<ProvinceEntity> getAllProvinces();

    @Query("DELETE FROM provinces")
    void clearTable();

    @Transaction
    default void clearAndInsert(List<ProvinceEntity> provinces) {
        clearTable();
        insertAll(provinces);
    }
}
