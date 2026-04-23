package com.fsrd.dealer.data.local.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.TypeConverters;

import com.fsrd.dealer.data.local.converter.CityConverter;
import com.google.gson.annotations.SerializedName;

import java.io.Serializable;
import java.util.List;

@Entity(tableName = "districts")
@TypeConverters(CityConverter.class)
public class DistrictEntity implements Serializable {

    @PrimaryKey
    private Integer id;

    @SerializedName("name")
    private String name;

    @SerializedName("city")
    private List<CityEntity> city;

    public DistrictEntity() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<CityEntity> getCity() {
        return city;
    }

    public void setCity(List<CityEntity> city) {
        this.city = city;
    }
}
