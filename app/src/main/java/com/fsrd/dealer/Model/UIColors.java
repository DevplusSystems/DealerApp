package com.fsrd.dealer.Model;


import android.graphics.Color;

public class UIColors {
    public static String[] arrayColors = {
            "#556FEE",
            "#FF7F00",
            "#FFBF00",
            "#623828",
            "#00F282",
            "#F2008C",
            "#00F2E9",
            "#AE20FF",
            "#FF0FFF",
            "#431B5A",
            "#60C239",
            "#ADFF12"};



    public static String getColorStr(int index) {
        return arrayColors[index];
    }


    public static int ColorApp = Color.parseColor("#2D6847");


    public static int DefultColor = Color.parseColor("#A0A0A0");

    public static int themeBarColor = Color.parseColor("#FF0000");
    public static int whiteColor = Color.parseColor("#ffffff");
    public static int blackColor = Color.parseColor("#000000");


}
