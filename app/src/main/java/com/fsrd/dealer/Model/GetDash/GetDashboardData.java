
package com.fsrd.dealer.Model.GetDash;

import java.io.Serializable;
import java.util.List;
import javax.annotation.Generated;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

@Generated("jsonschema2pojo")
public class GetDashboardData implements Serializable {

    @SerializedName("dealerId")
    @Expose
    private Integer dealerId;
    @SerializedName("name")
    @Expose
    private String name;

    @SerializedName("address")
    @Expose
    private UserAddress userAddress;
    @SerializedName("productIn")
    @Expose
    private Integer productIn;
    @SerializedName("productOut")
    @Expose
    private Integer productOut;
    @SerializedName("dealerCrops")
    @Expose
    private List<DealerCrop> dealerCrops;

    @SerializedName("provinces")
    @Expose
    private List<Province> provinces;



    public UserAddress getUserAddress() {
        return userAddress;
    }

    public void setUserAddress(UserAddress userAddress) {
        this.userAddress = userAddress;
    }

    public Integer getDealerId() {
        return dealerId;
    }

    public void setDealerId(Integer dealerId) {
        this.dealerId = dealerId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


    public Integer getProductIn() {
        return productIn;
    }

    public void setProductIn(Integer productIn) {
        this.productIn = productIn;
    }

    public Integer getProductOut() {
        return productOut;
    }

    public void setProductOut(Integer productOut) {
        this.productOut = productOut;
    }

    public List<DealerCrop> getDealerCrops() {
        return dealerCrops;
    }

    public void setDealerCrops(List<DealerCrop> dealerCrops) {
        this.dealerCrops = dealerCrops;
    }

    public List<Province> getProvinces() {
        return provinces;
    }

    public void setProvinces(List<Province> provinces) {
        this.provinces = provinces;
    }


}
