
package com.fsrd.dealer.Model.SeedInventory;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.fsrd.dealer.Model.UserModel.UserInfo;

import java.io.Serializable;
import java.util.List;

import javax.annotation.Generated;

@Generated("jsonschema2pojo")
public class AddSaleRecord implements Serializable {


    @SerializedName("created")
    @Expose
    private String created;
    @SerializedName("createdOn")
    @Expose
    private Integer createdOn;
    @SerializedName("type")
    @Expose
    private Integer type;
    @SerializedName("totalCount")
    @Expose
    private Integer totalCount;
    @SerializedName("serialNo")
    @Expose
    private Integer serialNo;
    @SerializedName("status")
    @Expose
    private Integer status;

    @SerializedName("orderNumber")
    @Expose
    private String orderNumber;
    @SerializedName("saleRecordId")
    @Expose
    private String saleRecordId;

    @SerializedName("farmer")
    @Expose
    private UserInfo userInfos;

    @SerializedName("saleDetail")
    @Expose
    private List<SaleDetails> saleDetails;

    public AddSaleRecord() {
    }

    public String getOrderNumber() {
        return orderNumber;
    }

    public void setOrderNumber(String orderNumber) {
        this.orderNumber = orderNumber;
    }

    public String getSaleRecordId() {
        return saleRecordId;
    }

    public void setSaleRecordId(String saleRecordId) {
        this.saleRecordId = saleRecordId;
    }

    public String getCreated() {
        return created;
    }

    public void setCreated(String created) {
        this.created = created;
    }

    public UserInfo getUserInfos() {
        return userInfos;
    }

    public void setUserInfos(UserInfo userInfos) {
        this.userInfos = userInfos;
    }

    public List<SaleDetails> getSaleDetails() {
        return saleDetails;
    }

    public void setSaleDetails(List<SaleDetails>SaleDetails) {
        this.saleDetails = saleDetails;
    }

    public Integer getCreatedOn() {
        return createdOn;
    }

    public void setCreatedOn(Integer createdOn) {
        this.createdOn = createdOn;
    }

    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public Integer getTotalCount() {
        return totalCount;
    }

    public void setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
    }

    public Integer getSerialNo() {
        return serialNo;
    }

    public void setSerialNo(Integer serialNo) {
        this.serialNo = serialNo;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public AddSaleRecord(String orderNumber, String saleRecordId, String created, UserInfo userInfos, List<SaleDetails> saleDetails) {
        this.orderNumber = orderNumber;
        this.saleRecordId = saleRecordId;
        this.created = created;
        this.userInfos = userInfos;
        this.saleDetails = saleDetails;
    }


}
