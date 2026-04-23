package com.fsrd.dealer.Helper;


import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;


import com.google.gson.Gson;
import com.fsrd.dealer.Model.GetDash.DealerCrop;
import com.fsrd.dealer.Model.GetDash.DealerCropVariety;
import com.fsrd.dealer.Model.SeedInventory.AddSaleRecord;
import com.fsrd.dealer.Model.SeedInventory.SaleDetails;
import com.fsrd.dealer.Model.UserModel.UserInfo;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class DatabaseManager
{
    private DatabaseHelper dbHelper;
    private final Context context;
    private SQLiteDatabase database;
    String orderno;
    public DatabaseManager(Context c) {
        context = c;
    }

    public DatabaseManager open() throws SQLException {
        dbHelper = new DatabaseHelper(context);
        database = dbHelper.getWritableDatabase();
        return this;
    }

    public void updateCateData(Integer itemId, Integer itemQuantity) {
        SQLiteDatabase db = this.dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(DatabaseHelper.COLUMN_CROP_COUNT, itemQuantity);
        String selection = DatabaseHelper.COLUMN_CROP_ID + " = ?";
        String[] selectionArgs = {String.valueOf(itemId)};
        db.update(DatabaseHelper.TABLE_CATEGORY_DATA, values, selection, selectionArgs);


    }
    public void updateSubCateData(Integer itemId, Integer itemQuantity) {
        SQLiteDatabase db = this.dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(DatabaseHelper.COLUMN_SUB_TOTALITEMS, itemQuantity);
        String selection = DatabaseHelper.COLUMN_MAIN_CROP_ID + " = ?";
        String[] selectionArgs = {String.valueOf(itemId)};
        db.update(DatabaseHelper.TABLE_SUB_CATEGORY_DATA, values, selection, selectionArgs);


    }

//    public void updateCateData() {
//
//        SQLiteDatabase db = this.dbHelper.getWritableDatabase();
//        for (DealerCrop categoryData : categoryDataList)
//
//        {
//            ContentValues values = new ContentValues();
//
//            values.put("cropId", categoryData.getCropId());
//            values.put("count", categoryData.getTotalItems());
//
//
//
////            String whereClause = DatabaseHelper.COLUMN_CROP_ID + " = ?";
////            String[] whereArgs = {String.valueOf(categoryData.getCropId())};
//
//
//            ///   db.update(DatabaseHelper.TABLE_CATEGORY_DATA, values, whereClause, whereArgs);
//
//
//            db.update(DatabaseHelper.TABLE_CATEGORY_DATA, values,
//                    DatabaseHelper.COLUMN_CROP_ID + " = " + categoryData.getCropId(), null);
//
//
//            List<DealerCropVariety> subCategoryDataList = categoryData.getDealerCropVariety();
//            for (DealerCropVariety subCategoryData : subCategoryDataList) {
//                updateSubCateData(categoryData.getCropId(), subCategoryData);
//            }
//
//        }
//        db.close();
//    }

//    public void updateSubCateData(int catId,DealerCropVariety subCategoryData) {
//        SQLiteDatabase db = this.dbHelper.getWritableDatabase();
//
//        ContentValues values = new ContentValues();
//        values.put(DatabaseHelper.COLUMN_MAIN_CROP_ID, subCategoryData.getCropId());
//        values.put(DatabaseHelper.COLUMN_SUB_TOTALITEMS, subCategoryData.getTotalItems());
//
////        database.update(DatabaseHelper.TABLE_SUB_CATEGORY_DATA, values,
////                DatabaseHelper.COLUMN_MAIN_CROP_ID + " = " + subCategoryData.getCropId()
////                        + " AND " + DatabaseHelper.COLUMN_SUB_CROP_NAME + " = '" + subCategoryData.getCropName() + "'", null);
////
//        String whereClause = DatabaseHelper.COLUMN_MAIN_CROP_ID + " = ? AND " +
//                DatabaseHelper.COLUMN_SUB_TOTALITEMS + " = ?";
//        String[] whereArgs = {String.valueOf(catId), String.valueOf(subCategoryData.getTotalItems())};
//
//        db.update(DatabaseHelper.TABLE_SUB_CATEGORY_DATA, values, whereClause, whereArgs);
//        db.close();
//    }
//

    public void updateCategoryData(List<DealerCrop> categoryDataList) {

        SQLiteDatabase db = this.dbHelper.getWritableDatabase();
        for (DealerCrop categoryData : categoryDataList)

        {
            ContentValues values = new ContentValues();
            values.put(DatabaseHelper.COLUMN_CROP_ID, categoryData.getCropId());
            values.put(DatabaseHelper.COLUMN_CROP_NAME, categoryData.getCropName());
            values.put(DatabaseHelper.COLUMN_IMAGE, categoryData.getImage());
            values.put(DatabaseHelper.COLUMN_CROP_COUNT, categoryData.getTotalItems());

//            values.put("cropId", data.getCropId());
//            values.put("cropName", data.getCropName());
//            values.put("image", data.getImage());
//            values.put("count", data.getTotalItems());



//            String whereClause = DatabaseHelper.COLUMN_CROP_ID + " = ?";
//            String[] whereArgs = {String.valueOf(categoryData.getCropId())};


         ///   db.update(DatabaseHelper.TABLE_CATEGORY_DATA, values, whereClause, whereArgs);


            db.update(DatabaseHelper.TABLE_CATEGORY_DATA, values,
                    DatabaseHelper.COLUMN_CROP_ID + " = " + categoryData.getCropId(), null);


            List<DealerCropVariety> subCategoryDataList = categoryData.getDealerCropVariety();
            for (DealerCropVariety subCategoryData : subCategoryDataList) {
                updateSubCategoryData(categoryData.getCropId(), subCategoryData);
            }

        }
       // db.close();
    }

    public void updateSubCategoryData(int catId,DealerCropVariety subCategoryData) {
        SQLiteDatabase db = this.dbHelper.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(DatabaseHelper.COLUMN_MAIN_CROP_ID, subCategoryData.getCropId());
        values.put(DatabaseHelper.COLUMN_SUB_CROP_NAME, subCategoryData.getCropName());
        values.put(DatabaseHelper.COLUMN_SUB_VARIETY_ID, subCategoryData.getVarietyId());
        values.put(DatabaseHelper.COLUMN_SUB_VARIETY_NAME, subCategoryData.getVarietyName());
        values.put(DatabaseHelper.COLUMN_SUB_LOTNUMBER, subCategoryData.getLotNumber());
        values.put(DatabaseHelper.COLUMN_SUB_TOTALITEMS, subCategoryData.getTotalItems());
        values.put(DatabaseHelper.COLUMN_SUB_IMAGE, subCategoryData.getImage());
        values.put(DatabaseHelper.COLUMN_SUB_PACKINGSIZE, subCategoryData.getPackingSize());
        values.put(DatabaseHelper.COLUMN_SUB_COMPANY_NAME, subCategoryData.getCompany());

//        database.update(DatabaseHelper.TABLE_SUB_CATEGORY_DATA, values,
//                DatabaseHelper.COLUMN_MAIN_CROP_ID + " = " + subCategoryData.getCropId()
//                        + " AND " + DatabaseHelper.COLUMN_SUB_CROP_NAME + " = '" + subCategoryData.getCropName() + "'", null);
//
        String whereClause = DatabaseHelper.COLUMN_MAIN_CROP_ID + " = ? AND " +
                DatabaseHelper.COLUMN_SUB_CROP_NAME + " = ?";
        String[] whereArgs = {String.valueOf(catId), subCategoryData.getCropName()};

        db.update(DatabaseHelper.TABLE_SUB_CATEGORY_DATA, values, whereClause, whereArgs);
       // db.close();
    }



    public void insertCategoryData(List<DealerCrop> categoryDataList)
    {
        database = this.dbHelper.getWritableDatabase();

        Log.e("HTTP"," main Dealer Crops "+ new Gson().toJson(categoryDataList));

        for (DealerCrop categoryData : categoryDataList)
        {
            ContentValues values = new ContentValues();
            values.put(DatabaseHelper.COLUMN_CROP_ID, categoryData.getCropId());
            values.put(DatabaseHelper.COLUMN_CROP_NAME,categoryData.getCropName());
            values.put(DatabaseHelper.COLUMN_IMAGE, categoryData.getImage());
            values.put(DatabaseHelper.COLUMN_TOTALITEMS, categoryData.getTotalItems());
            List<DealerCropVariety> subCategoryDataList = categoryData.getDealerCropVariety();

            for (DealerCropVariety dealerCropVariety : subCategoryDataList)
            {

                insertSubCategoryData(dealerCropVariety);


            }
            long rowId= database.insert(DatabaseHelper.TABLE_CATEGORY_DATA, null, values);
            // check if insertion was successful
            if (rowId == -1) {
                Log.d("HTTP", "Category ROW Insertion failed");
            } else {
                Log.d("HTTP", "Insertion successful, Category ROW ID: " + rowId);
            }
        }



    }


    public void insertDataList(List<DealerCrop> dataList) {
        SQLiteDatabase db = this.dbHelper.getWritableDatabase();

        for (DealerCrop data : dataList) {
            ContentValues values = new ContentValues();
            values.put("cropId", data.getCropId());
            values.put("cropName", data.getCropName());
            values.put("image", data.getImage());
            values.put("count", data.getTotalItems());
            List<DealerCropVariety> subCategoryDataList = data.getDealerCropVariety();

            db.insert("dealercatdata", null, values);

            for (DealerCropVariety dealerCropVariety : subCategoryDataList)
            {

                insertSubCategoryData(dealerCropVariety);


            }
        }

       // db.close();
    }
    public void insertSubCategoryData(DealerCropVariety  subCategoryData)
    {

        ContentValues values = new ContentValues();
        values.put(DatabaseHelper.COLUMN_MAIN_CROP_ID, subCategoryData.getCropId());
        values.put(DatabaseHelper.COLUMN_SUB_CROP_NAME, subCategoryData.getCropName());
        values.put(DatabaseHelper.COLUMN_SUB_VARIETY_ID, subCategoryData.getVarietyId());
        values.put(DatabaseHelper.COLUMN_SUB_VARIETY_NAME, subCategoryData.getVarietyName());
        values.put(DatabaseHelper.COLUMN_SUB_LOTNUMBER, subCategoryData.getLotNumber());
        values.put(DatabaseHelper.COLUMN_SUB_TOTALITEMS, subCategoryData.getTotalItems());
        values.put(DatabaseHelper.COLUMN_SUB_IMAGE, subCategoryData.getImage());
        values.put(DatabaseHelper.COLUMN_SUB_PACKINGSIZE, subCategoryData.getPackingSize());
        values.put(DatabaseHelper.COLUMN_SUB_COMPANY_NAME, subCategoryData.getCompany());
        long rowId=database.insert(DatabaseHelper.TABLE_SUB_CATEGORY_DATA, null, values);

        // check if insertion was successful
        if (rowId == -1) {
            Log.d("HTTP", "Insertion failed");
        } else {
            Log.d("HTTP", "Insertion successful, row ID: " + rowId);
        }

    }

    public boolean tableExists(String tableName) {
        SQLiteDatabase db = this.dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT name FROM sqlite_master WHERE type='table' AND name='" + tableName + "'", null);
        boolean exists = (cursor != null && cursor.moveToFirst());
        if (cursor != null) {
            cursor.close();
        }
        return exists;
    }
    public boolean isTableEmpty(String tableName) {
        SQLiteDatabase db = this.dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT COUNT(*) FROM " + tableName, null);
        cursor.moveToFirst();
        int count = cursor.getInt(0);
        cursor.close();
        return count == 0;
    }


    public void close() {
        dbHelper.close();
    }

    public List<DealerCrop> getAllCategoryData()
    {


        List<DealerCrop> categoryDataList = new ArrayList<>();

//        Cursor cursor = database.query(DatabaseHelper.TABLE_CATEGORY_DATA, null,
//                null, null, null, null, null);
//        SQLiteDatabase db = this.dbHelper.getReadableDatabase();
//        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_CATEGORY_DATA, null);




        String selectQuery = "SELECT * FROM " + DatabaseHelper.TABLE_CATEGORY_DATA;

        SQLiteDatabase db = this.dbHelper.getWritableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);


        if (cursor.moveToFirst())
        {
            do {
               // Integer id = (cursor.getInt(cursor.getColumnIndex(_ID)));
//               dealerCrop.setCropId(cursor.getInt(cursor.getColumnIndex(DatabaseHelper.COLUMN_CROP_ID)));
//               dealerCrop.setCropName(cursor.getString(cursor.getColumnIndex(DatabaseHelper.COLUMN_CROP_NAME)));
//                dealerCrop.setImage(cursor.getString(cursor.getColumnIndex(DatabaseHelper.COLUMN_IMAGE)));
//                dealerCrop.setTotalItems(cursor.getInt(cursor.getColumnIndex(DatabaseHelper.COLUMN_CROP_COUNT)));

                Integer catId = cursor.getInt(cursor.getColumnIndex(DatabaseHelper.COLUMN_CROP_ID));
                String catName = cursor.getString(cursor.getColumnIndex(DatabaseHelper.COLUMN_CROP_NAME));
                String image = cursor.getString(cursor.getColumnIndex(DatabaseHelper.COLUMN_IMAGE));
                Integer totalitem = cursor.getInt(cursor.getColumnIndex(DatabaseHelper.COLUMN_CROP_COUNT));



               List<DealerCropVariety> subCategoryDataList=getAllSubCategoryData(catId);

                DealerCrop dealerCrop = new DealerCrop(catId, catName, image, totalitem,subCategoryDataList);
                categoryDataList.add(dealerCrop);

            } while (cursor.moveToNext());
        }

        cursor.close();
    //    db.close();

        return categoryDataList;
    }

    public List<DealerCropVariety> getAllSubCategoryData(int cat_id) {
        List<DealerCropVariety> subCategoryDataList = new ArrayList<>();
        SQLiteDatabase db = this.dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + DatabaseHelper.TABLE_SUB_CATEGORY_DATA + " WHERE " + DatabaseHelper.COLUMN_CROP_ID + " = " + cat_id, null);

        if (cursor.moveToFirst()) {
            do {
                String company = cursor.getString(cursor.getColumnIndex(DatabaseHelper.COLUMN_SUB_COMPANY_NAME));
                Integer mainCatId = cursor.getInt(cursor.getColumnIndex(DatabaseHelper.COLUMN_MAIN_CROP_ID));
                String subCatName = cursor.getString(cursor.getColumnIndex(DatabaseHelper.COLUMN_SUB_CROP_NAME));
                String image = cursor.getString(cursor.getColumnIndex(DatabaseHelper.COLUMN_SUB_IMAGE));
                String lotnumber = cursor.getString(cursor.getColumnIndex(DatabaseHelper.COLUMN_SUB_LOTNUMBER));
                Integer packagesize = cursor.getInt(cursor.getColumnIndex(DatabaseHelper.COLUMN_SUB_PACKINGSIZE));
                Integer totalitems = cursor.getInt(cursor.getColumnIndex(DatabaseHelper.COLUMN_SUB_TOTALITEMS));
                Integer varietyid = cursor.getInt(cursor.getColumnIndex(DatabaseHelper.COLUMN_SUB_VARIETY_ID));
                String varietyname = cursor.getString(cursor.getColumnIndex(DatabaseHelper.COLUMN_SUB_VARIETY_NAME));

                DealerCropVariety subCategoryData = new DealerCropVariety(
                        company,mainCatId,subCatName,image,lotnumber,packagesize,totalitems,varietyid, varietyname);
                subCategoryDataList.add(subCategoryData);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();

        return subCategoryDataList;
    }


    public List<AddSaleRecord> getOrderList()
    {


        List<AddSaleRecord> addSaleRecordList = new ArrayList<>();
       // UserInfo userInfo=new UserInfo();

        String selectQuery = "SELECT * FROM " + DatabaseHelper.TABLE_FARMER_DATA;

        SQLiteDatabase db = this.dbHelper.getWritableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);


        if (cursor.moveToFirst())
        {
            do {
                // Integer id = (cursor.getInt(cursor.getColumnIndex(_ID)));
                String  farmerid= cursor.getString(cursor.getColumnIndex(DatabaseHelper.COLUMN_FARMER_ID));
                String farmercnic = cursor.getString(cursor.getColumnIndex(DatabaseHelper.COLUMN_FARMER_CNIC));
                Integer provid = cursor.getInt(cursor.getColumnIndex(DatabaseHelper.COLUMN_FARMER_PROVID));
                Integer distid = cursor.getInt(cursor.getColumnIndex(DatabaseHelper.COLUMN_FARMER_DISTID));
                Integer cityid = cursor.getInt(cursor.getColumnIndex(DatabaseHelper.COLUMN_FARMER_CITYID));
                String farmeraddr = cursor.getString(cursor.getColumnIndex(DatabaseHelper.COLUMN_FARMER_ADDRESS));
                String farmermobileno = cursor.getString(cursor.getColumnIndex(DatabaseHelper.COLUMN_FARMER_MOBILENO));
                String farmerprovname = cursor.getString(cursor.getColumnIndex(DatabaseHelper.COLUMN_FARMER_PROVNAME));
                String farmerdistname = cursor.getString(cursor.getColumnIndex(DatabaseHelper.COLUMN_FARMER_DISTNAME));
                String farmercityname = cursor.getString(cursor.getColumnIndex(DatabaseHelper.COLUMN_FARMER_CITYNAME));
                String farmename = cursor.getString(cursor.getColumnIndex(DatabaseHelper.COLUMN_FARMER_NAME));
                String farmerorderno = cursor.getString(cursor.getColumnIndex(DatabaseHelper.COLUMN_MAIN_FARMER_ORDERNO));

//                userInfo.setFarmerId(cursor.getString(cursor.getColumnIndex(DatabaseHelper.COLUMN_FARMER_ID)));
//                userInfo.setCnic(cursor.getString(cursor.getColumnIndex(DatabaseHelper.COLUMN_FARMER_CNIC)));
//                userInfo.setProvinceId(cursor.getInt(cursor.getColumnIndex(DatabaseHelper.COLUMN_FARMER_PROVID)));
//                userInfo.setDistrictId(cursor.getInt(cursor.getColumnIndex(DatabaseHelper.COLUMN_FARMER_DISTID)));
//                userInfo.setCityId(cursor.getInt(cursor.getColumnIndex(DatabaseHelper.COLUMN_FARMER_CITYID)));
//                userInfo.setAddress(cursor.getString(cursor.getColumnIndex(DatabaseHelper.COLUMN_FARMER_ADDRESS)));
//                userInfo.setMobileNumber(cursor.getString(cursor.getColumnIndex(DatabaseHelper.COLUMN_FARMER_MOBILENO)));
//                userInfo.setProvincName(cursor.getString(cursor.getColumnIndex(DatabaseHelper.COLUMN_FARMER_PROVNAME)));
//                userInfo.setDistrictName(cursor.getString(cursor.getColumnIndex(DatabaseHelper.COLUMN_FARMER_DISTNAME)));
//                userInfo.setCityName(cursor.getString(cursor.getColumnIndex(DatabaseHelper.COLUMN_FARMER_CITYNAME)));
//                userInfo.setFarmerName(cursor.getString(cursor.getColumnIndex(DatabaseHelper.COLUMN_FARMER_NAME)));
//                userInfo.setOrderno(cursor.getString(cursor.getColumnIndex(DatabaseHelper.COLUMN_MAIN_FARMER_ORDERNO)));





//                addSaleRecord.setOrderNumber("");
//                addSaleRecord.setSaleRecordId(null);
//                addSaleRecord.setCreated("");


                UserInfo  userInfo = new UserInfo(
                        farmerid, farmercnic,
                        provid, distid,cityid,
                        farmeraddr,farmermobileno,
                        farmerprovname,farmerdistname,farmercityname,farmerorderno,farmename);

                List<SaleDetails> saleDetailsList = getAllSaleData(farmerorderno);

                AddSaleRecord addSaleRecord=new AddSaleRecord("",null,"",userInfo,saleDetailsList);
                addSaleRecordList.add(addSaleRecord);
            } while (cursor.moveToNext());
        }
        cursor.close();
        //    db.close();

        return addSaleRecordList;
    }

    public List<SaleDetails> getAllSaleData(String cat_id)
    {

        List<SaleDetails> subCategoryDataList = new ArrayList<>();
        SQLiteDatabase db = this.dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + DatabaseHelper.TABLE_SALEDETAIL_DATA + " WHERE " + DatabaseHelper.COLUMN_SALE_ORDERNO + " = " + cat_id, null);

        if (cursor.moveToFirst()) {
            do {
                String lotnumer = cursor.getString(cursor.getColumnIndex(DatabaseHelper.COLUMN_SALE_LOTNUMBER));
                Integer cropid = cursor.getInt(cursor.getColumnIndex(DatabaseHelper.COLUMN_SALE_CROP_ID));
                Integer varietyid = cursor.getInt(cursor.getColumnIndex(DatabaseHelper.COLUMN_SALE_VARIETY_ID));
                Integer numberofbags = cursor.getInt(cursor.getColumnIndex(DatabaseHelper.COLUMN_SALE_NUMBEROFBAGS));
                Integer packing = cursor.getInt(cursor.getColumnIndex(DatabaseHelper.COLUMN_SALE_PACKINGSIZE));
                String cropname = cursor.getString(cursor.getColumnIndex(DatabaseHelper.COLUMN_SALE_CROP_NAME));
                String varietyname = cursor.getString(cursor.getColumnIndex(DatabaseHelper.COLUMN_SALE_VARIETY_NAME));
                String orderno = cursor.getString(cursor.getColumnIndex(DatabaseHelper.COLUMN_SALE_ORDERNO));

                SaleDetails subCategoryData = new SaleDetails(
                        lotnumer,cropid,varietyid,numberofbags,packing,cropname,varietyname,orderno);
                subCategoryDataList.add(subCategoryData);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();

        return subCategoryDataList;
    }





    public void insertSaleDataList(AddSaleRecord data)
    {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddhhmmss", Locale.getDefault());
        String sdate = sdf.format(new Date());
        orderno="01"+sdate;

        SQLiteDatabase db = this.dbHelper.getWritableDatabase();

//        for (AddSaleRecord data : addSaleRecords) {
            ContentValues values = new ContentValues();
            values.put(DatabaseHelper.COLUMN_FARMER_ID, data.getUserInfos().getFarmerId());
            values.put(DatabaseHelper.COLUMN_FARMER_CNIC, data.getUserInfos().getCnic());
            values.put(DatabaseHelper.COLUMN_FARMER_PROVID, data.getUserInfos().getProvinceId());
            values.put(DatabaseHelper.COLUMN_FARMER_DISTID, data.getUserInfos().getDistrictId());
            values.put(DatabaseHelper.COLUMN_FARMER_CITYID, data.getUserInfos().getCityId());
            values.put(DatabaseHelper.COLUMN_FARMER_ADDRESS, data.getUserInfos().getAddress());
            values.put(DatabaseHelper.COLUMN_FARMER_MOBILENO, data.getUserInfos().getMobileNumber());
            values.put(DatabaseHelper.COLUMN_FARMER_PROVNAME, data.getUserInfos().getProvincName());
            values.put(DatabaseHelper.COLUMN_FARMER_DISTNAME, data.getUserInfos().getDistrictName());
            values.put(DatabaseHelper.COLUMN_FARMER_CITYNAME, data.getUserInfos().getCityName());
            values.put(DatabaseHelper.COLUMN_FARMER_NAME, data.getUserInfos().getFarmerName());
            values.put(DatabaseHelper.COLUMN_MAIN_FARMER_ORDERNO,orderno);
            List<SaleDetails> subCategoryDataList = data.getSaleDetails();

          long rowId = db.insert("farmer", null, values);

            if (rowId == -1) {
                Log.d("HTTP", "Insertion failed");
            } else {
                Log.d("HTTP", "Insertion successful, row ID: " + rowId);
            }

            for (SaleDetails dealerCropVariety : subCategoryDataList)
            {

                insertSaleData(dealerCropVariety,orderno);


            }
      //  }

        db.close();
    }

    private void insertSaleData(SaleDetails data, String orderno)
    {
        ContentValues values = new ContentValues();
        values.put(DatabaseHelper.COLUMN_SALE_ORDERNO,orderno);
        values.put(DatabaseHelper.COLUMN_SALE_LOTNUMBER, data.getLotnumber());
        values.put(DatabaseHelper.COLUMN_SALE_CROP_ID, data.getCrop());
        values.put(DatabaseHelper.COLUMN_SALE_VARIETY_ID, data.getVariety());
        values.put(DatabaseHelper.COLUMN_SALE_NUMBEROFBAGS, data.getNumberOfBagsSold());
        values.put(DatabaseHelper.COLUMN_SALE_PACKINGSIZE, data.getPackingSize());
        values.put(DatabaseHelper.COLUMN_SALE_CROP_NAME, data.getCropname());
        values.put(DatabaseHelper.COLUMN_SALE_VARIETY_NAME, data.getVarietyName());
        values.put(DatabaseHelper.COLUMN_SALE_STATUS, 0); // true

        long rowId=database.insert(DatabaseHelper.TABLE_SALEDETAIL_DATA, null, values);

        // check if insertion was successful
        if (rowId == -1) {
            Log.d("HTTP", "Insertion failed");
        } else {
            Log.d("HTTP", "Insertion successful, row ID: " + rowId);
        }

    }

//    public void removeItemFromlist(String itemName) {
//        SQLiteDatabase db = dbHelper.getWritableDatabase();
//        String selection = DatabaseHelper.COLUMN_SALE_ORDERNO + " = ?";
//        String[] selectionArgs = {itemName};
//       long rowId= db.delete(DatabaseHelper.TABLE_SALEDETAIL_DATA, selection, selectionArgs);
//        Log.d("HTTP", "Delete successful, row ID: " + rowId);
//
//
//    }

    public void removeItemFromlist(String itemName) {
        SQLiteDatabase db = this.dbHelper.getWritableDatabase();
        long rowId=db.delete(DatabaseHelper.TABLE_SALEDETAIL_DATA, DatabaseHelper.COLUMN_SALE_ORDERNO + "=?", new String[]{itemName});
        db.close();
        Log.d("HTTP", "Delete successful, row ID: " + rowId);

    }

    public void clearTable(String tableName) {
        SQLiteDatabase db = this.dbHelper.getWritableDatabase();
        db.execSQL("DELETE FROM " + tableName);

        //  List<GetFieldInspectData> getFieldInspectDataList
//        for (GetFieldInspectData data : getFieldInspectDataList) {
//            db.delete(DatabaseHelper.FIELDINSPECTFORM, DatabaseHelper.COLUMN_FORM_ID + "=?", new String[]{String.valueOf(data.getId())});
//            db.delete(DatabaseHelper.TABLE_SINGLEFIELD_DATA, DatabaseHelper.COLUMN_FIELDINSPREQID + "=?", new String[]{String.valueOf(data.getId())});
//            db.delete(DatabaseHelper.TABLE_SINGLEFIELD_LOCATIONDATA, DatabaseHelper.COLUMN_SINGLEFIELD_LOCID + "=?", new String[]{String.valueOf(data.getId())});
//            db.delete(DatabaseHelper.TABLE_SINGLEFIELD_LOCATIONADDRESSDATA, DatabaseHelper.COLUMN_SINGLEFIELD_MAINLOCID + "=?", new String[]{String.valueOf(data.getId())});
//            db.delete(DatabaseHelper.TABLE_ADDCROPINSPECT_DATA, DatabaseHelper.COLUMN_ADDCROPINSPECT_FIELDINSPREQID + "=?", new String[]{String.valueOf(data.getId())});
//            db.delete(DatabaseHelper.TABLE_ADDCROPINSPECT_CURRENTLOCDATA, DatabaseHelper.COLUMN_ADDCROPINSPECT_CURRENTLOCID + "=?", new String[]{String.valueOf(data.getId())});
//            db.delete(DatabaseHelper.TABLE_ADDCROPINSPECT_FORMERLOCDATA, DatabaseHelper.COLUMN_ADDCROPINSPECT_FORMERLOCID + "=?", new String[]{String.valueOf(data.getId())});
//            db.delete(DatabaseHelper.TABLE_ADDCROPINSPECT_PINLOCATIONADDRESSDATA, DatabaseHelper.COLUMN_ADDCROPINSPECT_FORMERPINLOCADDRID + "=?", new String[]{String.valueOf(data.getId())});
//            db.delete(DatabaseHelper.TABLE_ADDCROPINSPECT_LOCATIONDATA, DatabaseHelper.COLUMN_ADDCROPINSPECT_LOCID + "=?", new String[]{String.valueOf(data.getId())});
//            db.delete(DatabaseHelper.TABLE_ADDCROPINSPECT_LOCATIONADDRESSDATA, DatabaseHelper.COLUMN_ADDCROPINSPECT_MAINLOCID + "=?", new String[]{String.valueOf(data.getId())});
//            db.delete(DatabaseHelper.TABLE_ADDCROPINSPECT_CATEGORYLIST, DatabaseHelper.COLUMN_ADDCROPINSPECT_FIELDMAINID + "=?", new String[]{String.valueOf(data.getId())});
//
//        }
        db.close();
    }


    public void deleteItem(String itemName) {
        SQLiteDatabase db = this.dbHelper.getWritableDatabase();
        db.delete(DatabaseHelper.TABLE_FARMER_DATA, DatabaseHelper.COLUMN_MAIN_FARMER_ORDERNO + "=?", new String[]{itemName});
        db.delete(DatabaseHelper.TABLE_SALEDETAIL_DATA, DatabaseHelper.COLUMN_SALE_ORDERNO + "=?", new String[]{itemName});
        db.close();
    }

//    public void deleteAllItems() {
//        SQLiteDatabase db = this.dbHelper.getWritableDatabase();
//        db.delete(DatabaseHelper.TABLE_FARMER_DATA, null, null);
//        db.delete(DatabaseHelper.TABLE_SALEDETAIL_DATA, null, null);
//        db.close();
//    }


}

