package com.fsrd.dealer.data.local.converter;

import androidx.room.TypeConverter;

import com.fsrd.dealer.data.local.entity.CityEntity;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.List;

public class CityConverter {

    @TypeConverter
    public String fromCityList(List<CityEntity> list) {
        if (list == null) {
            return null;
        }
        Gson gson = new Gson();
        Type type = new TypeToken<List<CityEntity>>() {}.getType();
        return gson.toJson(list, type);
    }

    @TypeConverter
    public List<CityEntity> toCityList(String json) {
        if (json == null) {
            return null;
        }
        Gson gson = new Gson();
        Type type = new TypeToken<List<CityEntity>>() {}.getType();
        return gson.fromJson(json, type);
    }
}
