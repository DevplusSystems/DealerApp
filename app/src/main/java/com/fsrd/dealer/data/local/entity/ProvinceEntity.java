package com.fsrd.dealer.data.local.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.TypeConverters;

import com.fsrd.dealer.data.local.converter.DistrictConverter;
import com.google.gson.annotations.SerializedName;

import java.io.Serializable;
import java.util.List;

@Entity(tableName = "provinces")
@TypeConverters(DistrictConverter.class)
public class ProvinceEntity implements Serializable {

    @PrimaryKey
    private Integer id;

    @SerializedName("name")
    private String name;

    @SerializedName("district")
    private List<DistrictEntity> district;

    public ProvinceEntity() {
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

    public List<DistrictEntity> getDistrict() {
        return district;
    }

    public void setDistrict(List<DistrictEntity> district) {
        this.district = district;
    }
}
