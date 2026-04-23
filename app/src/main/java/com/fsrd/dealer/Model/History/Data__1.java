
package com.fsrd.dealer.Model.History;

import java.util.List;
import javax.annotation.Generated;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

@Generated("jsonschema2pojo")
public class Data__1 {

    @SerializedName("totalCount")
    @Expose
    private Integer totalCount;
    @SerializedName("dataList")
    @Expose
    private List<GetHistoryData> dataList;

    public Integer getTotalCount() {
        return totalCount;
    }

    public void setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
    }

    public List<GetHistoryData> getDataList() {
        return dataList;
    }

    public void setDataList(List<GetHistoryData> dataList) {
        this.dataList = dataList;
    }

}
