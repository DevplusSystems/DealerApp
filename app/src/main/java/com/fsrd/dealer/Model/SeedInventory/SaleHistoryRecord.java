
package com.fsrd.dealer.Model.SeedInventory;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.io.Serializable;
import java.util.List;

import javax.annotation.Generated;

@Generated("jsonschema2pojo")
public class SaleHistoryRecord implements Serializable {


    @SerializedName("totalCount")
    @Expose
    private Integer totalCount;

    @SerializedName("dataList")
    @Expose
    private List<AddSaleRecord> addSaleRecords;

    public Integer getTotalCount() {
        return totalCount;
    }

    public void setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
    }


    public List<AddSaleRecord> getAddSaleRecords() {
        return addSaleRecords;
    }

    public void setAddSaleRecords(List<AddSaleRecord> addSaleRecords) {
        this.addSaleRecords = addSaleRecords;
    }
}
