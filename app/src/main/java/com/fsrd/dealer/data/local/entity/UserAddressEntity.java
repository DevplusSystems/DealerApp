package com.fsrd.dealer.data.local.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

@Entity(tableName = "user_address")
public class UserAddressEntity implements Serializable {

    @PrimaryKey(autoGenerate = true)
    private Integer uid;

    @SerializedName("address")
    private String address;

    @SerializedName("province")
    private String province;

    @SerializedName("district")
    private String district;

    @SerializedName("city")
    private String city;

    public UserAddressEntity() {
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getProvince() {
        return province;
    }

    public void setProvince(String province) {
        this.province = province;
    }

    public String getDistrict() {
        return district;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public Integer getUid() {
        return uid;
    }

    public void setUid(Integer uid) {
        this.uid = uid;
    }
}
