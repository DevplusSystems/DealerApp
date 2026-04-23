package com.fsrd.dealer.Helper;

import android.provider.BaseColumns;

public final class CartContract {
    private CartContract() {
    }

    public static class CartEntry implements BaseColumns {
        public static final String TABLE_NAME = "cart";
        public static final String COLUMN_ITEM_COMPANY = "item_company";
        public static final String COLUMN_ITEM_CROPID = "item_cropid";
        public static final String COLUMN_ITEM_CROP = "item_crop";
        public static final String COLUMN_ITEM_IMAGEURL = "item_imageurl";
        public static final String COLUMN_ITEM_NAME = "item_name";
        public static final String COLUMN_ITEM_PACKGSIZE = "item_packagsize";
        public static final String COLUMN_ITEM_TOTALITEM = "item_totalitem";
        public static final String COLUMN_ITEM_VARIETYID = "item_varietyid";
        public static final String COLUMN_ITEM_VARIETY = "item_variety";
        public static final String COLUMN_ITEM_QUANTITY = "item_quantity";


    }
}
