package com.fsrd.dealer.data.local.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import com.fsrd.dealer.data.local.entity.UserAddressEntity;

@Dao
public interface UserAddressDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(UserAddressEntity userAddress);

    @Query("SELECT * FROM user_address LIMIT 1")
    UserAddressEntity getUserAddress();

    @Query("DELETE FROM user_address")
    void clearTable();
}
