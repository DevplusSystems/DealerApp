
package com.fsrd.dealer.Model.ProductItemList;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import javax.annotation.Generated;

@Generated("jsonschema2pojo")
public class ProductSearchItemList {



    @SerializedName("id")
    @Expose
    private Integer id;

    @SerializedName("crop")
    @Expose
    private String crop;
    @SerializedName("variety")
    @Expose
    private String variety;
    @SerializedName("company")
    @Expose
    private String company;
    @SerializedName("totalItems")
    @Expose
    private Integer totalItems;

    @SerializedName("lotnumber")
    @Expose
    private String lotnumber;

    public String getLotnumber() {
        return lotnumber;
    }

    public void setLotnumber(String lotnumber) {
        this.lotnumber = lotnumber;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCrop() {
        return crop;
    }

    public void setCrop(String crop) {
        this.crop = crop;
    }

    public String getvariety() {
        return variety;
    }

    public void setvariety(String variety) {
        this.variety = variety;
    }

    public String getcompany() {
        return company;
    }

    public void setcompany(String company) {
        this.company = company;
    }

    public Integer gettotalItems() {
        return totalItems;
    }

    public void settotalItems(Integer totalItems) {
        this.totalItems = totalItems;
    }

}
