package com.fsrd.dealer.Helper;

import static android.provider.BaseColumns._ID;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper
{
    private static final String DATABASE_NAME = "dealerCrops.db";
    private static final int DATABASE_VERSION = 1;


    // Category
    public static final String TABLE_CATEGORY_DATA = "dealercatdata";
    public static final String COLUMN_CROP_ID = "cropId";
    public static final String COLUMN_CROP_NAME = "cropName";
    public static final String COLUMN_IMAGE = "image";
    public static final String COLUMN_CROP_COUNT = "count";
    public static final String COLUMN_TOTALITEMS = "totalItems";



    // Sub Categoty
    public static final String TABLE_SUB_CATEGORY_DATA = "dealsubcrop";
    public static final String COLUMN_SUB_COMPANY_NAME = "company";
    public static final String COLUMN_MAIN_CROP_ID = "cropId";
    public static final String COLUMN_SUB_CROP_NAME = "cropName";
    public static final String COLUMN_SUB_IMAGE = "image";
    public static final String COLUMN_SUB_LOTNUMBER = "lotNumber";
    public static final String COLUMN_SUB_PACKINGSIZE = "packingSize";
    public static final String COLUMN_SUB_TOTALITEMS = "totalItems";
    public static final String COLUMN_SUB_VARIETY_ID = "varietyId";
    public static final String COLUMN_SUB_VARIETY_NAME = "varietyName";

    //   <-----  SaleDetails------>
    public static final String TABLE_SALEDETAIL_DATA = "saledetail";
    public static final String COLUMN_SALE_LOTNUMBER = "lotNumber";
    public static final String COLUMN_SALE_CROP_ID = "cropId";
    public static final String COLUMN_SALE_VARIETY_ID = "varietyId";
    public static final String COLUMN_SALE_NUMBEROFBAGS = "numberOfBagsSold";
    public static final String COLUMN_SALE_PACKINGSIZE = "packingSize";
    public static final String COLUMN_SALE_CROP_NAME = "cropName";
    public static final String COLUMN_SALE_VARIETY_NAME = "varietyName";
    public static final String COLUMN_SALE_ORDERNO = "orderno";
    public static final String COLUMN_SALE_STATUS = "sale_status";

    //    <------END SaleDetails------>


    //    <------FARMER INFO------>
    public static final String TABLE_FARMER_DATA = "farmer";
    public static final String COLUMN_FARMER_ID = "id";
    public static final String COLUMN_FARMER_CNIC = "cnic";
    public static final String COLUMN_FARMER_PROVID = "provinceId";
    public static final String COLUMN_FARMER_DISTID = "districtId";
    public static final String COLUMN_FARMER_CITYID = "cityId";
    public static final String COLUMN_FARMER_ADDRESS = "address";
    public static final String COLUMN_FARMER_MOBILENO = "mobileNumber";
    public static final String COLUMN_FARMER_PROVNAME = "provinceName";
    public static final String COLUMN_FARMER_DISTNAME = "districtName";
    public static final String COLUMN_FARMER_CITYNAME = "cityName";
    public static final String COLUMN_FARMER_NAME = "farmerName";
    public static final String COLUMN_MAIN_FARMER_ORDERNO = "orderno";


    //    <------END FARMER INFO------>



    private static final String CREATE_TABLE_CATEGORY_DATA = "CREATE TABLE "
            + TABLE_CATEGORY_DATA + "("
            + COLUMN_CROP_ID + " INTEGER PRIMARY KEY ,"
            + COLUMN_CROP_NAME + " TEXT,"
            + COLUMN_IMAGE + " TEXT,"
            + COLUMN_CROP_COUNT + " INTEGER "
            + ")";

    private static final String CREATE_TABLE_SUB_CATEGORY_DATA = "CREATE TABLE "
            + TABLE_SUB_CATEGORY_DATA + "("
            + COLUMN_MAIN_CROP_ID + " INTEGER PRIMARY KEY,"
            + COLUMN_SUB_CROP_NAME + " TEXT,"
            + COLUMN_SUB_VARIETY_ID + " INTEGER,"
            + COLUMN_SUB_VARIETY_NAME + " TEXT,"
            + COLUMN_SUB_LOTNUMBER + " TEXT,"
            + COLUMN_SUB_TOTALITEMS + " INTEGER,"
            + COLUMN_SUB_IMAGE + " TEXT,"
            + COLUMN_SUB_PACKINGSIZE + " INTEGER,"
            + COLUMN_SUB_COMPANY_NAME + " TEXT,"
            + "FOREIGN KEY(" + COLUMN_MAIN_CROP_ID + ") REFERENCES " + TABLE_CATEGORY_DATA + "(" + COLUMN_CROP_ID + ")"
            + ")";



    private static final String CREATE_TABLE_FARMER_DATA = "CREATE TABLE "
            + TABLE_FARMER_DATA + "("
            + COLUMN_MAIN_FARMER_ORDERNO + " INTEGER PRIMARY KEY,"
            + COLUMN_FARMER_ID + " TEXT ,"
            + COLUMN_FARMER_CNIC + " TEXT,"
            + COLUMN_FARMER_PROVID + " TEXT,"
            + COLUMN_FARMER_DISTID + " TEXT,"
            + COLUMN_FARMER_CITYID + " TEXT,"
            + COLUMN_FARMER_ADDRESS + " TEXT,"
            + COLUMN_FARMER_MOBILENO + " TEXT,"
            + COLUMN_FARMER_PROVNAME + " TEXT,"
            + COLUMN_FARMER_DISTNAME + " TEXT,"
            + COLUMN_FARMER_CITYNAME + " TEXT,"
            + COLUMN_FARMER_NAME + " TEXT "
            + ")";

    private static final String CREATE_TABLE_SALE_DATA = "CREATE TABLE "
            + TABLE_SALEDETAIL_DATA + "("
            + _ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
            + COLUMN_SALE_ORDERNO + " INTEGER ,"
            + COLUMN_SALE_LOTNUMBER + " TEXT ,"
            + COLUMN_SALE_CROP_ID + " TEXT,"
            + COLUMN_SALE_VARIETY_ID + " TEXT,"
            + COLUMN_SALE_NUMBEROFBAGS + " TEXT,"
            + COLUMN_SALE_PACKINGSIZE + " TEXT,"
            + COLUMN_SALE_CROP_NAME + " TEXT,"
            + COLUMN_SALE_VARIETY_NAME + " TEXT,"
            + COLUMN_SALE_STATUS + " INTEGER,"
            + "FOREIGN KEY(" + COLUMN_SALE_ORDERNO + ") REFERENCES " + TABLE_FARMER_DATA + "(" + COLUMN_MAIN_FARMER_ORDERNO + ")"
            + ")";





    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_TABLE_CATEGORY_DATA);
        db.execSQL(CREATE_TABLE_SUB_CATEGORY_DATA);
        db.execSQL(CREATE_TABLE_SALE_DATA);
        db.execSQL(CREATE_TABLE_FARMER_DATA);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CATEGORY_DATA);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_SUB_CATEGORY_DATA);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_SALEDETAIL_DATA);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_FARMER_DATA);
        onCreate(db);
    }

}