package com.fsrd.dealer.Model.GetDash;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import javax.annotation.Generated;

@Generated("jsonschema2pojo")
public class HistoryPayLoad
{
    @SerializedName("start")
    @Expose
    private Integer start;
    @SerializedName("limit")
    @Expose
    private Integer limit;
    @SerializedName("sort")
    @Expose
    private String sort;

    @SerializedName("order")
    @Expose
    private String order;

    public Integer getStart() {
        return start;
    }

    public void setStart(Integer start) {
        this.start = start;
    }

    public Integer getLimit() {
        return limit;
    }

    public void setLimit(Integer limit) {
        this.limit = limit;
    }

    public String getSort() {
        return sort;
    }

    public void setSort(String sort) {
        this.sort = sort;
    }

    public String getOrder() {
        return order;
    }

    public void setOrder(String order) {
        this.order = order;
    }


    public HistoryPayLoad(Integer start, Integer limit, String sort, String order) {
        this.start = start;
        this.limit = limit;
        this.sort = sort;
        this.order = order;
    }
}
