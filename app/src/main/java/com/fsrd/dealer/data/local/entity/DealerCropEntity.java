package com.fsrd.dealer.data.local.entity;

import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;
import androidx.room.TypeConverters;

import com.fsrd.dealer.data.local.converter.DealerCropVarietyConverter;
import com.google.gson.annotations.SerializedName;

import java.io.Serializable;
import java.util.List;

@Entity(tableName = "dealer_crops")
@TypeConverters(DealerCropVarietyConverter.class)
public class DealerCropEntity implements Serializable {

    @PrimaryKey
    private Integer id;

    @SerializedName("cropId")
    private Integer cropId;

    @SerializedName("cropName")
    private String cropName;

    @SerializedName("image")
    private String image;

    @SerializedName("totalItems")
    private Integer totalItems;

    @SerializedName("dealerCropVariety")
    private List<DealerCropVarietyEntity> dealerCropVariety;
    @Ignore
    public DealerCropEntity() {
    }

    public DealerCropEntity(Integer cropId, String cropName, String image, Integer totalItems, List<DealerCropVarietyEntity> dealerCropVariety) {
        this.cropId = cropId;
        this.cropName = cropName;
        this.image = image;
        this.totalItems = totalItems;
        this.dealerCropVariety = dealerCropVariety;
    }

    public Integer getCropId() {
        return cropId;
    }

    public void setCropId(Integer cropId) {
        this.cropId = cropId;
    }

    public String getCropName() {
        return cropName;
    }

    public void setCropName(String cropName) {
        this.cropName = cropName;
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

    public List<DealerCropVarietyEntity> getDealerCropVariety() {
        return dealerCropVariety;
    }

    public void setDealerCropVariety(List<DealerCropVarietyEntity> dealerCropVariety) {
        this.dealerCropVariety = dealerCropVariety;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }
}
