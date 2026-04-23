package com.fsrd.dealer.Model.GetDash;


import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import javax.annotation.Generated;

@Generated("jsonschema2pojo")
public class DealerCropSubCategory
{
    @SerializedName("varietyId")
    @Expose
    private Integer varietyId;
    @SerializedName("totalItems")
    @Expose
    private Integer totalItems;
    @SerializedName("varietyName")
    @Expose
    private String varietyName;

    public Integer getVarietyId() {
        return varietyId;
    }

    public void setVarietyId(Integer varietyId) {
        this.varietyId = varietyId;
    }

    public Integer getTotalItems() {
        return totalItems;
    }

    public void setTotalItems(Integer totalItems) {
        this.totalItems = totalItems;
    }

    public String getVarietyName() {
        return varietyName;
    }

    public void setVarietyName(String varietyName) {
        this.varietyName = varietyName;
    }
}
