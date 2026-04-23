package com.fsrd.dealer.data.local.converter;

import androidx.room.TypeConverter;

import com.fsrd.dealer.data.local.entity.DealerCropVarietyEntity;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.List;

public class DealerCropVarietyConverter {

    @TypeConverter
    public String fromDealerCropVarietyList(List<DealerCropVarietyEntity> list) {
        if (list == null) {
            return null;
        }
        Gson gson = new Gson();
        Type type = new TypeToken<List<DealerCropVarietyEntity>>() {}.getType();
        return gson.toJson(list, type);
    }

    @TypeConverter
    public List<DealerCropVarietyEntity> toDealerCropVarietyList(String json) {
        if (json == null) {
            return null;
        }
        Gson gson = new Gson();
        Type type = new TypeToken<List<DealerCropVarietyEntity>>() {}.getType();
        return gson.fromJson(json, type);
    }
}
