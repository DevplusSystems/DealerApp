package com.fsrd.dealer.data.local.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

@Entity(tableName = "dealer_crop_varieties")
public class DealerCropVarietyEntity implements Serializable {

    @PrimaryKey
    private Integer id;

    @SerializedName("varietyId")
    private Integer varietyId;

    @SerializedName("varietyName")
    private String varietyName;

    @SerializedName("image")
    private String image;

    @SerializedName("totalItems")
    private Integer totalItems;

    public DealerCropVarietyEntity() {
    }

    public Integer getVarietyId() {
        return varietyId;
    }

    public void setVarietyId(Integer varietyId) {
        this.varietyId = varietyId;
    }

    public String getVarietyName() {
        return varietyName;
    }

    public void setVarietyName(String varietyName) {
        this.varietyName = varietyName;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public Integer getTotalItems() {
        return totalItems;
    }

    public void setTotalItems(Integer totalItems) {
        this.totalItems = totalItems;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }
}
