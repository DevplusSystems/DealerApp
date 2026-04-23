
package com.fsrd.dealer.Model.UserModel;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

import javax.annotation.Generated;

@Generated("jsonschema2pojo")
public class UserInfo implements Serializable{


    @SerializedName("farmerId")
    @Expose
    private String farmerId=null;

    @SerializedName("farmerName")
    @Expose
    private String FarmerName;
    @SerializedName("cnic")
    @Expose
    private String cnic;

    @SerializedName("mobileNumber")
    @Expose
    private String mobileNumber;

    @SerializedName("address")
    @Expose
    private String address;
    @SerializedName("provinceId")
    @Expose
    private Integer provinceId;

    @SerializedName("districtId")
    @Expose
    private Integer districtId;
    @SerializedName("cityId")
    @Expose
    private Integer cityId;

    @SerializedName("provinceName")
    @Expose
    private String provincName;

    @SerializedName("districtName")
    @Expose
    private String districtName;


    @SerializedName("cityName")
    @Expose
    private String cityName;

    @SerializedName("orderno")
    @Expose
    private String orderno;

    public String getOrderno() {
        return orderno;
    }

    public void setOrderno(String orderno) {
        this.orderno = orderno;
    }

    public UserInfo() {
    }

    public String getProvincName() {
        return provincName;
    }

    public void setProvincName(String provincName) {
        this.provincName = provincName;
    }

    public String getDistrictName() {
        return districtName;
    }

    public void setDistrictName(String districtName) {
        this.districtName = districtName;
    }

    public String getCityName() {
        return cityName;
    }

    public void setCityName(String cityName) {
        this.cityName = cityName;
    }

    public String getFarmerId() {
        return farmerId;
    }

    public void setFarmerId(String farmerId) {
        this.farmerId = farmerId;
    }

    public String getFarmerName() {
        return FarmerName;
    }

    public void setFarmerName(String farmerName) {
        this.FarmerName = farmerName;
    }

    public String getCnic() {
        return cnic;
    }

    public void setCnic(String cnic) {
        this.cnic = cnic;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Integer getProvinceId() {
        return provinceId;
    }

    public void setProvinceId(Integer provinceId) {
        this.provinceId = provinceId;
    }

    public Integer getDistrictId() {
        return districtId;
    }

    public void setDistrictId(Integer districtId) {
        this.districtId = districtId;
    }

    public Integer getCityId() {
        return cityId;
    }

    public void setCityId(Integer cityId) {
        this.cityId = cityId;
    }

//    public UserInfo() {
//    }
//
    public UserInfo(String farmerId, String cnic ,
                    Integer provinceId, Integer districtId,
                    Integer cityId, String address,
                    String mobileNumber,String provincName,String cityName,String districtName,String orderno,String farmername) {
        this.farmerId = farmerId;
        this.cnic = cnic;
        this.provinceId = provinceId;
        this.districtId = districtId;
        this.cityId = cityId;
        this.address = address;
        this.mobileNumber = mobileNumber;
        this.provincName = provincName;
        this.districtName = districtName;
        this.cityName = cityName;
        this.FarmerName = farmername;
        this.orderno = orderno;
    }
}
