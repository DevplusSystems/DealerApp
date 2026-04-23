
package com.fsrd.dealer.Model.History;

import javax.annotation.Generated;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

@Generated("jsonschema2pojo")
public class SaleDetail {

    @SerializedName("lotNumber")
    @Expose
    private String lotNumber;
    @SerializedName("crop")
    @Expose
    private Integer crop;
    @SerializedName("variety")
    @Expose
    private Integer variety;
    @SerializedName("numberOfBagsSold")
    @Expose
    private Integer numberOfBagsSold;
    @SerializedName("packingSize")
    @Expose
    private Integer packingSize;
    @SerializedName("cropName")
    @Expose
    private String cropName;
    @SerializedName("varietyName")
    @Expose
    private String varietyName;

    public String getLotNumber() {
        return lotNumber;
    }

    public void setLotNumber(String lotNumber) {
        this.lotNumber = lotNumber;
    }

    public Integer getCrop() {
        return crop;
    }

    public void setCrop(Integer crop) {
        this.crop = crop;
    }

    public Integer getVariety() {
        return variety;
    }

    public void setVariety(Integer variety) {
        this.variety = variety;
    }

    public Integer getNumberOfBagsSold() {
        return numberOfBagsSold;
    }

    public void setNumberOfBagsSold(Integer numberOfBagsSold) {
        this.numberOfBagsSold = numberOfBagsSold;
    }

    public Integer getPackingSize() {
        return packingSize;
    }

    public void setPackingSize(Integer packingSize) {
        this.packingSize = packingSize;
    }

    public String getCropName() {
        return cropName;
    }

    public void setCropName(String cropName) {
        this.cropName = cropName;
    }

    public String getVarietyName() {
        return varietyName;
    }

    public void setVarietyName(String varietyName) {
        this.varietyName = varietyName;
    }

}
