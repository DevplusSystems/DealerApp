package com.fsrd.dealer.data.local.converter;

import androidx.room.TypeConverter;

import com.fsrd.dealer.data.local.entity.DistrictEntity;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.List;

public class DistrictConverter {

    @TypeConverter
    public String fromDistrictList(List<DistrictEntity> list) {
        if (list == null) {
            return null;
        }
        Gson gson = new Gson();
        Type type = new TypeToken<List<DistrictEntity>>() {}.getType();
        return gson.toJson(list, type);
    }

    @TypeConverter
    public List<DistrictEntity> toDistrictList(String json) {
        if (json == null) {
            return null;
        }
        Gson gson = new Gson();
        Type type = new TypeToken<List<DistrictEntity>>() {}.getType();
        return gson.fromJson(json, type);
    }
}
