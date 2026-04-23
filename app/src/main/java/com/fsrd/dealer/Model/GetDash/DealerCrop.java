
package com.fsrd.dealer.Model.GetDash;

import javax.annotation.Generated;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.io.Serializable;
import java.util.List;

@Generated("jsonschema2pojo")
public class DealerCrop  implements Serializable
{


    @SerializedName("id")
    @Expose
    private Integer id;
    @SerializedName("cropId")
    @Expose
    private Integer cropId;
    @SerializedName("cropName")
    @Expose
    private String cropName;
    @SerializedName("image")
    @Expose
    private String image;


    @SerializedName("totalItems")
    @Expose
    private Integer totalItems;

    @SerializedName("dealerCropVariety")
    @Expose
    private List<DealerCropVariety> dealerCropVariety;



    public Integer getCropId() {
        return cropId;
    }

    public void setCropId(Integer cropId) {
        this.cropId = cropId;
    }

    public String getCropName() {
        return cropName;
    }

    public void setCropName(String cropName) {
        this.cropName = cropName;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public Integer getTotalItems() {
        return totalItems;
    }

    public void setTotalItems(Integer totalItems) {
        this.totalItems = totalItems;
    }

    public List<DealerCropVariety> getDealerCropVariety() {
        return dealerCropVariety;
    }

    public void setDealerCropVariety(List<DealerCropVariety> dealerCropVariety) {
        this.dealerCropVariety = dealerCropVariety;
    }


    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public DealerCrop() {
    }

    public DealerCrop(Integer cropId, String cropName, String image, Integer totalItems, List<DealerCropVariety> dealerCropVariety) {
        this.cropId = cropId;
        this.cropName = cropName;
        this.image = image;
        this.totalItems = totalItems;
        this.dealerCropVariety=dealerCropVariety;
    }


    //    @SerializedName("cropId")
//    @Expose
//    private Integer cropId;
//    @SerializedName("cropName")
//    @Expose
//    private String cropName;
//    @SerializedName("image")
//    @Expose
//    private String image;
//
//    @SerializedName("totalItems")
//    @Expose
//    private Integer totalItems;
//
//    public Integer getCropId() {
//        return cropId;
//    }
//
//    public void setCropId(Integer cropId) {
//        this.cropId = cropId;
//    }
//
//    public String getCropName() {
//        return cropName;
//    }
//
//    public void setCropName(String cropName) {
//        this.cropName = cropName;
//    }
//
//    public String getImage() {
//        return image;
//    }
//
//    public void setImage(String image) {
//        this.image = image;
//    }
//
//    public Integer getTotalItems() {
//        return totalItems;
//    }
//
//    public void setTotalItems(Integer totalItems) {
//        this.totalItems = totalItems;
//    }

}
