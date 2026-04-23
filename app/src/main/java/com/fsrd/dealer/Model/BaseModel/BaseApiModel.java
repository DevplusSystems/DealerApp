
package com.fsrd.dealer.Model.BaseModel;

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
    private Message message;

    public BaseModel<T> getData() {
        return data;
    }

    public void setData(BaseModel<T> data) {
        this.data = data;
    }

    public Message getMessage() {
        return message;
    }

    public void setMessage(Message message) {
        this.message = message;
    }

}
