package com.fsrd.dealer.Helper;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.fsrd.dealer.Model.CartItem;
import com.fsrd.dealer.Model.GetDash.DealerCropVariety;
import com.fsrd.dealer.Model.SeedInventory.SaleDetails;

import java.util.ArrayList;
import java.util.List;

public class CartDbHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "cart.db";
    private static final int DATABASE_VERSION = 1;

    public CartDbHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String SQL_CREATE_CART_TABLE = "CREATE TABLE " + CartContract.CartEntry.TABLE_NAME + " ("
                + CartContract.CartEntry._ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + CartContract.CartEntry.COLUMN_ITEM_NAME + " TEXT NOT NULL, "
                + CartContract.CartEntry.COLUMN_ITEM_CROP + " TEXT NOT NULL, "
                + CartContract.CartEntry.COLUMN_ITEM_COMPANY + " TEXT NOT NULL, "
                + CartContract.CartEntry.COLUMN_ITEM_VARIETY + " TEXT NOT NULL, "
                + CartContract.CartEntry.COLUMN_ITEM_TOTALITEM + " INTEGER NOT NULL, "
                + CartContract.CartEntry.COLUMN_ITEM_IMAGEURL + " TEXT NOT NULL, "
                + CartContract.CartEntry.COLUMN_ITEM_CROPID + " INTEGER NOT NULL, "
                + CartContract.CartEntry.COLUMN_ITEM_VARIETYID + " INTEGER NOT NULL, "
                + CartContract.CartEntry.COLUMN_ITEM_PACKGSIZE + " INTEGER NOT NULL, "
                + CartContract.CartEntry.COLUMN_ITEM_QUANTITY + " INTEGER NOT NULL DEFAULT 1);";

        db.execSQL(SQL_CREATE_CART_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Nothing for now
    }

//    public void addItemToCart(String itemName) {
//        SQLiteDatabase db = getWritableDatabase();
//
//        ContentValues values = new ContentValues();
//        values.put(CartContract.CartEntry.COLUMN_ITEM_NAME, itemName);
//
//        db.insert(CartContract.CartEntry.TABLE_NAME, null, values);
//    }

    public void addItemToCart(DealerCropVariety cartItem) {
        SQLiteDatabase db = getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(CartContract.CartEntry.COLUMN_ITEM_COMPANY, cartItem.getCompany());
        values.put(CartContract.CartEntry.COLUMN_ITEM_CROPID, cartItem.getCropId());
        values.put(CartContract.CartEntry.COLUMN_ITEM_CROP, cartItem.getCropName());
        values.put(CartContract.CartEntry.COLUMN_ITEM_IMAGEURL, cartItem.getImage());
        values.put(CartContract.CartEntry.COLUMN_ITEM_NAME, cartItem.getLotNumber());
        values.put(CartContract.CartEntry.COLUMN_ITEM_PACKGSIZE, cartItem.getPackingSize());
        values.put(CartContract.CartEntry.COLUMN_ITEM_TOTALITEM, cartItem.getTotalItems());
        values.put(CartContract.CartEntry.COLUMN_ITEM_VARIETYID, cartItem.getVarietyId());
        values.put(CartContract.CartEntry.COLUMN_ITEM_VARIETY, cartItem.getVarietyName());
        values.put(CartContract.CartEntry.COLUMN_ITEM_QUANTITY, 1);

        // Check if the item already exists in the cart
        Cursor cursor = db.query(
                CartContract.CartEntry.TABLE_NAME,
                new String[]{CartContract.CartEntry._ID, CartContract.CartEntry.COLUMN_ITEM_QUANTITY},
                CartContract.CartEntry.COLUMN_ITEM_NAME + " = ?",
                new String[]{cartItem.getLotNumber()},
                null,
                null,
                null
        );

        if (cursor.moveToFirst()) {
            // If the item already exists in the cart, increment its quantity
            int quantity = cursor.getInt(cursor.getColumnIndex(CartContract.CartEntry.COLUMN_ITEM_QUANTITY));
            quantity++;

            ContentValues updatedValues = new ContentValues();
            updatedValues.put(CartContract.CartEntry.COLUMN_ITEM_QUANTITY, quantity);

            db.update(
                    CartContract.CartEntry.TABLE_NAME,
                    updatedValues,
                    CartContract.CartEntry.COLUMN_ITEM_NAME + " = ?",
                    new String[]{cartItem.getLotNumber()}
            );
        } else {
            // If the item does not already exist in the cart, insert a new row
            db.insert(CartContract.CartEntry.TABLE_NAME, null, values);
        }

        cursor.close();
    }

    public void updateItemQuantity(String itemId, int itemQuantity) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(CartContract.CartEntry.COLUMN_ITEM_QUANTITY, itemQuantity);
        String selection = CartContract.CartEntry._ID + " = ?";
        String[] selectionArgs = {String.valueOf(itemId)};
        db.update(CartContract.CartEntry.TABLE_NAME, values, selection, selectionArgs);


    }

    public void removeItemFromCart(String itemName) {
        SQLiteDatabase db = getWritableDatabase();
        String selection = CartContract.CartEntry.COLUMN_ITEM_NAME + " = ?";
        String[] selectionArgs = {itemName};
        db.delete(CartContract.CartEntry.TABLE_NAME, selection, selectionArgs);
    }

    public List<CartItem> getAllItemsInCart() {
        List<CartItem> items = new ArrayList<>();
//
//        CartItem cartItem = new CartItem();
        List<SaleDetails> saleDetailsList = new ArrayList<>();

//        SQLiteDatabase db = getReadableDatabase();


//        Cursor cursor = db.query(
//                CartContract.CartEntry.TABLE_NAME,
//                new String[]{CartContract.CartEntry._ID, CartContract.CartEntry.COLUMN_ITEM_NAME, CartContract.CartEntry.COLUMN_ITEM_QUANTITY},
//                null,
//                null,
//                null,
//                null,
//                null
//        );

        String selectQuery = "SELECT * FROM " + CartContract.CartEntry.TABLE_NAME;

        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor.moveToFirst()) {
            do {


//                cartItem.setItemName(cursor.getString(cursor.getColumnIndex(CartContract.CartEntry.COLUMN_ITEM_NAME)));
//                cartItem.setVariety(cursor.getString(cursor.getColumnIndex(CartContract.CartEntry.COLUMN_ITEM_VARIETY)));
//                cartItem.setCrop(cursor.getString(cursor.getColumnIndex(CartContract.CartEntry.COLUMN_ITEM_CROP)));
//                cartItem.setTotalItems(cursor.getInt(cursor.getColumnIndex(CartContract.CartEntry.COLUMN_ITEM_TOTALITEM)));
//                cartItem.setItemQuantity(cursor.getInt(cursor.getColumnIndex(CartContract.CartEntry.COLUMN_ITEM_QUANTITY)));
//
//                items.add(cartItem);
//

                String id = String.valueOf(cursor.getInt(cursor.getColumnIndex(CartContract.CartEntry._ID)));
                String itemName = cursor.getString(cursor.getColumnIndex(CartContract.CartEntry.COLUMN_ITEM_NAME));
                String crop = cursor.getString(cursor.getColumnIndex(CartContract.CartEntry.COLUMN_ITEM_CROP));
                String company = cursor.getString(cursor.getColumnIndex(CartContract.CartEntry.COLUMN_ITEM_COMPANY));
                int totalitmes = cursor.getInt(cursor.getColumnIndex(CartContract.CartEntry.COLUMN_ITEM_TOTALITEM));
                String variety = cursor.getString(cursor.getColumnIndex(CartContract.CartEntry.COLUMN_ITEM_VARIETY));
                int itemQuantity = cursor.getInt(cursor.getColumnIndex(CartContract.CartEntry.COLUMN_ITEM_QUANTITY));
                String image = cursor.getString(cursor.getColumnIndex(CartContract.CartEntry.COLUMN_ITEM_IMAGEURL));
                int packag = cursor.getInt(cursor.getColumnIndex(CartContract.CartEntry.COLUMN_ITEM_PACKGSIZE));
                int cropid = cursor.getInt(cursor.getColumnIndex(CartContract.CartEntry.COLUMN_ITEM_CROPID));
                int vartyid = cursor.getInt(cursor.getColumnIndex(CartContract.CartEntry.COLUMN_ITEM_VARIETYID));


//
//                cartItem.setId(cursor.getInt(cursor.getColumnIndex(CartContract.CartEntry._ID)));
//                cartItem.setItemName(cursor.getString(cursor.getColumnIndex(CartContract.CartEntry.COLUMN_ITEM_NAME)));
//                cartItem.setCropname(cursor.getString(cursor.getColumnIndex(CartContract.CartEntry.COLUMN_ITEM_CROP)));
//                cartItem.setCompany(cursor.getString(cursor.getColumnIndex(CartContract.CartEntry.COLUMN_ITEM_COMPANY)));
//                cartItem.setTotalItems(cursor.getInt(cursor.getColumnIndex(CartContract.CartEntry.COLUMN_ITEM_TOTALITEM)));
//                cartItem.setVarietyName(cursor.getString(cursor.getColumnIndex(CartContract.CartEntry.COLUMN_ITEM_VARIETY)));
//                cartItem.setItemQuantity(cursor.getInt(cursor.getColumnIndex(CartContract.CartEntry.COLUMN_ITEM_QUANTITY)));
//                cartItem.setImageUrl(cursor.getString(cursor.getColumnIndex(CartContract.CartEntry.COLUMN_ITEM_IMAGEURL)));
//                cartItem.setPackingSize(cursor.getInt(cursor.getColumnIndex(CartContract.CartEntry.COLUMN_ITEM_PACKGSIZE)));
//                cartItem.setCrop(cursor.getInt(cursor.getColumnIndex(CartContract.CartEntry.COLUMN_ITEM_CROPID)));
//                cartItem.setVariety(cursor.getInt(cursor.getColumnIndex(CartContract.CartEntry.COLUMN_ITEM_VARIETYID));
//                String orderno = "";


                CartItem cartItem =
                        new CartItem(id, itemName, itemQuantity,
                                crop, company, variety, totalitmes,
                                image, packag, cropid, vartyid);

//                SaleDetails saleDetails = new SaleDetails(
//                        itemName, cropid, vartyid, itemQuantity, packag, crop, variety, orderno);


//                SaleDetails saleDetails =
//                        new SaleDetails(itemName,cropid,
//                                vartyid,itemQuantity,packag,crop,variety,orderno);


                items.add(cartItem);
//                saleDetailsList.add(saleDetails);
            } while (cursor.moveToNext());
        }

        cursor.close();

        return items;
    }

    public List<SaleDetails> getAllItemsInCartSelect() {

        List<SaleDetails> saleDetailsList = new ArrayList<>();

//        SQLiteDatabase db = getReadableDatabase();


//        Cursor cursor = db.query(
//                CartContract.CartEntry.TABLE_NAME,
//                new String[]{CartContract.CartEntry._ID, CartContract.CartEntry.COLUMN_ITEM_NAME, CartContract.CartEntry.COLUMN_ITEM_QUANTITY},
//                null,
//                null,
//                null,
//                null,
//                null
//        );

        String selectQuery = "SELECT * FROM " + CartContract.CartEntry.TABLE_NAME;

        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor.moveToFirst()) {
            do {


//                cartItem.setItemName(cursor.getString(cursor.getColumnIndex(CartContract.CartEntry.COLUMN_ITEM_NAME)));
//                cartItem.setVariety(cursor.getString(cursor.getColumnIndex(CartContract.CartEntry.COLUMN_ITEM_VARIETY)));
//                cartItem.setCrop(cursor.getString(cursor.getColumnIndex(CartContract.CartEntry.COLUMN_ITEM_CROP)));
//                cartItem.setTotalItems(cursor.getInt(cursor.getColumnIndex(CartContract.CartEntry.COLUMN_ITEM_TOTALITEM)));
//                cartItem.setItemQuantity(cursor.getInt(cursor.getColumnIndex(CartContract.CartEntry.COLUMN_ITEM_QUANTITY)));
//
//                items.add(cartItem);
//

                String id = String.valueOf(cursor.getInt(cursor.getColumnIndex(CartContract.CartEntry._ID)));
                String itemName = cursor.getString(cursor.getColumnIndex(CartContract.CartEntry.COLUMN_ITEM_NAME));
                String crop = cursor.getString(cursor.getColumnIndex(CartContract.CartEntry.COLUMN_ITEM_CROP));
                String company = cursor.getString(cursor.getColumnIndex(CartContract.CartEntry.COLUMN_ITEM_COMPANY));
                int totalitmes = cursor.getInt(cursor.getColumnIndex(CartContract.CartEntry.COLUMN_ITEM_TOTALITEM));
                String variety = cursor.getString(cursor.getColumnIndex(CartContract.CartEntry.COLUMN_ITEM_VARIETY));
                int itemQuantity = cursor.getInt(cursor.getColumnIndex(CartContract.CartEntry.COLUMN_ITEM_QUANTITY));
                String image = cursor.getString(cursor.getColumnIndex(CartContract.CartEntry.COLUMN_ITEM_IMAGEURL));
                int packag = cursor.getInt(cursor.getColumnIndex(CartContract.CartEntry.COLUMN_ITEM_PACKGSIZE));
                int cropid = cursor.getInt(cursor.getColumnIndex(CartContract.CartEntry.COLUMN_ITEM_CROPID));
                int vartyid = cursor.getInt(cursor.getColumnIndex(CartContract.CartEntry.COLUMN_ITEM_VARIETYID));
                String orderno = "";


                CartItem cartItem =
                        new CartItem(id, itemName, itemQuantity,
                                crop, company, variety, totalitmes,
                                image, packag, cropid, vartyid);
//                SaleDetails saleDetails =
//                        new SaleDetails(itemName,cropid,
//                                vartyid,itemQuantity,packag,crop,variety);

                SaleDetails saleDetails = new SaleDetails(
                        itemName, cropid, vartyid, itemQuantity, packag, crop, variety, orderno);

                saleDetailsList.add(saleDetails);
            } while (cursor.moveToNext());
        }

        cursor.close();

        return saleDetailsList;
    }

    public void clearCart() {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(CartContract.CartEntry.TABLE_NAME, null, null);
        db.close();
    }


//    public Cursor getAllItemsInCart() {
//        SQLiteDatabase db = getReadableDatabase();
//
//        String[] projection = {
//                CartContract.CartEntry._ID,
//                CartContract.CartEntry.COLUMN_ITEM_NAME,
//                CartContract.CartEntry.COLUMN_ITEM_QUANTITY
//        };
//
//        Cursor cursor = db.query(
//                CartContract.CartEntry.TABLE_NAME,
//                projection,
//                null,
//                null,
//                null,
//                null,
//                null
//        );
//
//        return cursor;
//    }
}
