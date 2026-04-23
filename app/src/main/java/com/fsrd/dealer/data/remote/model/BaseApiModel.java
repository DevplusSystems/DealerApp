package com.fsrd.dealer.data.remote.model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import javax.annotation.Generated;

@Generated("jsonschema2pojo")
public class BaseApiModel<T> {

    @SerializedName("data")
    @Expose
    private BaseModel<T> data;
    @SerializedName("message")
    @Expose
    private String message;

    public BaseModel<T> getData() {
        return data;
    }

    public void setData(BaseModel<T> data) {
        this.data = data;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
