package com.fsrd.dealer.Model.SeedInventory;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

import javax.annotation.Generated;

@Generated("jsonschema2pojo")
public class SaleDetails implements Serializable {

    @SerializedName("lotnumber")
    @Expose
    private String lotnumber;
    @SerializedName("cropId")
    @Expose
    private Integer crop;
    @SerializedName("varietyId")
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
    private String cropname;
    @SerializedName("company")
    @Expose
    private String Company;
    @SerializedName("varietyName")
    @Expose
    private String VarietyName;
    @SerializedName("orderno")
    @Expose
    private String orderno;

    public String getOrderno() {
        return orderno;
    }

    public void setOrderno(String orderno) {
        this.orderno = orderno;
    }

    public String getLotnumber() {
        return lotnumber;
    }

    public void setLotnumber(String lotnumber) {
        this.lotnumber = lotnumber;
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

    public String getCropname() {
        return cropname;
    }

    public void setCropname(String cropname) {
        this.cropname = cropname;
    }

    public String getVarietyName() {
        return VarietyName;
    }

    public void setVarietyName(String varietyName) {
        VarietyName = varietyName;
    }

    public String getCompany() {
        return Company;
    }

    public void setCompany(String company) {
        Company = company;
    }

    public SaleDetails(String lotnumber, Integer crop,
                       Integer variety, Integer numberOfBagsSold,
                       Integer packingSize, String cropname,
                       String varietyName, String orderno) {
        this.lotnumber = lotnumber;
        this.crop = crop;
        this.variety = variety;
        this.numberOfBagsSold = numberOfBagsSold;
        this.packingSize = packingSize;
        this.cropname = cropname;
        this.VarietyName = varietyName;
        this.orderno=orderno;

    }





}