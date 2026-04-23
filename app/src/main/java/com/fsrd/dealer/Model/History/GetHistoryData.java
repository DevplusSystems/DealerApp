
package com.fsrd.dealer.Model.History;

import java.util.List;
import javax.annotation.Generated;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

@Generated("jsonschema2pojo")
public class GetHistoryData {

    @SerializedName("orderNumber")
    @Expose
    private String orderNumber;
    @SerializedName("saleRecordId")
    @Expose
    private String saleRecordId;
    @SerializedName("created")
    @Expose
    private String created;
    @SerializedName("createdOn")
    @Expose
    private Integer createdOn;
    @SerializedName("type")
    @Expose
    private Integer type;
    @SerializedName("farmer")
    @Expose
    private Farmer farmer;
    @SerializedName("saleDetail")
    @Expose
    private List<SaleDetail> saleDetail;
    @SerializedName("totalCount")
    @Expose
    private Integer totalCount;
    @SerializedName("serialNo")
    @Expose
    private Integer serialNo;
    @SerializedName("status")
    @Expose
    private Integer status;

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

    public Farmer getFarmer() {
        return farmer;
    }

    public void setFarmer(Farmer farmer) {
        this.farmer = farmer;
    }

    public List<SaleDetail> getSaleDetail() {
        return saleDetail;
    }

    public void setSaleDetail(List<SaleDetail> saleDetail) {
        this.saleDetail = saleDetail;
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

}
