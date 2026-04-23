package com.fsrd.dealer.Model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

import javax.annotation.Generated;

@Generated("jsonschema2pojo")
public class CartItem implements Serializable {

    @SerializedName("id")
    @Expose
    private String id;

    @SerializedName("crop")
    @Expose
    private String cropname;
    @SerializedName("variety")
    @Expose
    private String VarietyName;
    @SerializedName("totalItems")
    @Expose
    private Integer totalItems;

    @SerializedName("company")
    @Expose
    private String Company;

    @SerializedName("lotnumber")
    @Expose
    private String lotnumber;

    @SerializedName("cropId")
    @Expose
    private Integer crop;
    @SerializedName("varietyId")
    @Expose
    private Integer variety;

    @SerializedName("imageUrl")
    @Expose
    private String imageUrl;

    @SerializedName("packingSize")
    @Expose
    private Integer packingSize;

    private String ItemName;
    private Integer ItemQuantity;

    public Integer getTotalItems() {
        return totalItems;
    }

    public void setTotalItems(Integer totalItems) {
        this.totalItems = totalItems;
    }

    public String getCropname() {
        return cropname;
    }

    public void setCropname(String crop) {
        this.cropname = crop;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getVarietyName() {
        return VarietyName;
    }

    public void setVarietyName(String varietyName) {
        VarietyName = varietyName;
    }
    public String getLotnumber() { return lotnumber;}
    public void setLotnumber(String lotnumber) {
        this.lotnumber = lotnumber;
    }

    public String getItemName() {
        return ItemName;
    }

    public void setItemName(String itemName) {
        ItemName = itemName;
    }


    public Integer getItemQuantity() {
        return ItemQuantity;
    }

    public void setItemQuantity(Integer itemQuantity) {
        ItemQuantity = itemQuantity;
    }


    public String getCompany() {
        return Company;
    }

    public void setCompany(String company) {
        Company = company;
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

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public Integer getPackingSize() {
        return packingSize;
    }

    public void setPackingSize(Integer packingSize) {
        this.packingSize = packingSize;
    }

    public CartItem() {
    }

    public CartItem(String id, String itemName,
                    Integer itemQuantity, String crop,
                    String company, String varietyName,
                    Integer stotalItems, String imageurl, Integer packagsize, Integer cropid, Integer varietyid) {
        this.id = id;
        ItemName = itemName;
        ItemQuantity = itemQuantity;
        cropname =crop;
        Company =company;
        VarietyName = varietyName;
        totalItems=stotalItems;
        imageUrl=imageurl;
        this.crop =cropid;
        this.variety =varietyid;
        packingSize=packagsize;


    }
}