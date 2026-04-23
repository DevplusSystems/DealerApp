package com.fsrd.dealer.data.remote.model.GetDash;

import com.fsrd.dealer.data.local.entity.DealerCropEntity;
import com.fsrd.dealer.data.local.entity.ProvinceEntity;
import com.fsrd.dealer.data.local.entity.UserAddressEntity;

import java.io.Serializable;
import java.util.List;

public class GetDashboardData implements Serializable {

    private Integer dealerId;
    private String name;
    private UserAddressEntity userAddress;
    private Integer productIn;
    private Integer productOut;
    private List<DealerCropEntity> dealerCrops;
    private List<ProvinceEntity> provinces;

    public UserAddressEntity getUserAddress() {
        return userAddress;
    }

    public void setUserAddress(UserAddressEntity userAddress) {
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

    public List<DealerCropEntity> getDealerCrops() {
        return dealerCrops;
    }

    public void setDealerCrops(List<DealerCropEntity> dealerCrops) {
        this.dealerCrops = dealerCrops;
    }

    public List<ProvinceEntity> getProvinces() {
        return provinces;
    }

    public void setProvinces(List<ProvinceEntity> provinces) {
        this.provinces = provinces;
    }
}
