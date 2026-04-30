
package com.fsrd.dealer.Model.GetDash;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

import javax.annotation.Generated;

@Generated("jsonschema2pojo")
public class DealerCropVariety implements Serializable
{

    @SerializedName("id")
    @Expose
    private Integer id;

    @SerializedName("varietyId")
    @Expose
    private Integer varietyId;
    @SerializedName("varietyName")
    @Expose
    private String varietyName;
    @SerializedName("totalItems")
    @Expose
    private Integer totalItems;
    @SerializedName("image")
    @Expose
    private String image;
    @SerializedName("lotNumber")
    @Expose
    private String lotNumber;
    @SerializedName("packingSize")
    @Expose
    private Integer packingSize;
    @SerializedName("cropId")
    @Expose
    private Integer cropId;


    @SerializedName("cropName")
    @Expose
    private String cropName;
    @SerializedName("company")
    @Expose
    private String company;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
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

    public Integer getTotalItems() {
        return totalItems;
    }

    public void setTotalItems(Integer totalItems) {
        this.totalItems = totalItems;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getLotNumber() {
        return lotNumber;
    }

    public void setLotNumber(String lotNumber) {
        this.lotNumber = lotNumber;
    }

    public Integer getPackingSize() {
        return packingSize;
    }

    public void setPackingSize(Integer packingSize) {
        this.packingSize = packingSize;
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

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }


    public DealerCropVariety( String company,Integer cropId,String cropName,String image,
                              String lotNumber,Integer packingSize,
                              Integer totalItems,Integer varietyId,
                              String varietyName) {
        this.varietyId = varietyId;
        this.varietyName = varietyName;
        this.totalItems = totalItems;
        this.image = image;
        this.lotNumber = lotNumber;
        this.packingSize = packingSize;
        this.cropId = cropId;
        this.cropName = cropName;
        this.company = company;
    }

    public DealerCropVariety() {
    }
}

