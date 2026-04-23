package com.fsrd.dealer.UI;


import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.google.gson.Gson;
import com.fsrd.dealer.Adapter.DealerCrop.CropGridAdapter;
import com.fsrd.dealer.Adapter.DealerCrop.CropSubGridAdapter;
import com.fsrd.dealer.Adapter.DealerCrop.DealerCropCatAdapter;
import com.fsrd.dealer.Helper.DatabaseHelper;
import com.fsrd.dealer.Helper.DatabaseManager;
import com.fsrd.dealer.Hundler.ApiHandler;
import com.fsrd.dealer.Model.BaseModel.BaseApiModel;
import com.fsrd.dealer.Model.CustomProgressDialogue;
import com.fsrd.dealer.Model.GetDash.DealerCrop;
import com.fsrd.dealer.Model.GetDash.DealerCropVariety;
import com.fsrd.dealer.Model.GetDash.GetDashboardData;
import com.fsrd.dealer.Model.GetDash.UserAddress;
import com.fsrd.dealer.Model.SeedInventory.AddSaleRecord;
import com.fsrd.dealer.Model.SyncProgressDialogue;
import com.fsrd.dealer.Model.UIColors;
import com.fsrd.dealer.R;
import com.fsrd.dealer.Utility.ItemAnimation;
import com.fsrd.dealer.Utility.SessionManager;
import com.fsrd.dealer.databinding.ActivityMainBinding;
import com.fsrd.dealer.databinding.DialogLogoutBinding;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class MainActivity extends AppCompatActivity {


    ActivityMainBinding binding;
    SessionManager sessionManager;
    CustomProgressDialogue dialog;
    SyncProgressDialogue syncProgressDialogue;
    private GetDashboardData getDashboardData;
    private UserAddress obj;

    private List<AddSaleRecord> recordList = new ArrayList<>();

    DatabaseHelper dbHelper = new DatabaseHelper(MainActivity.this);
    DatabaseManager databaseManager;

    private DialogLogoutBinding logoutBinding;
    private List<DealerCropVariety> dealerCropSubCategory = new ArrayList<>();
    private List<DealerCrop> dealerCropList = new ArrayList<>();

    private int animation_type = ItemAnimation.BOTTOM_UP;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = binding.inflate(getLayoutInflater());
        View view = binding.getRoot();
        setContentView(view);
//        setContentView(R.layout.activity_main);

        sessionManager = new SessionManager(this);


        dialog = new CustomProgressDialogue(MainActivity.this);
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        dialog.setCanceledOnTouchOutside(false);

        syncProgressDialogue = new SyncProgressDialogue(MainActivity.this);
        syncProgressDialogue.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        syncProgressDialogue.setCanceledOnTouchOutside(false);


      //  isNetworkConnectionAvailable();

        transparentStatusAndNavigation();




//        // Create a periodic work request to sync data every 30 minutes
//        PeriodicWorkRequest syncWorkRequest =
//                new PeriodicWorkRequest.Builder(SyncWorker.class, 1, TimeUnit.MINUTES)
//                        .build();
//
//        // Schedule the sync job using WorkManager
//        WorkManager.getInstance(this).enqueue(syncWorkRequest);


        SharedPreferences mPrefs = getSharedPreferences("shared preferences", Context.MODE_PRIVATE);
        SharedPreferences.Editor prefsEditor = mPrefs.edit();
        Gson gson = new Gson();
        String json = mPrefs.getString("useraddr", "");
        obj = gson.fromJson(json, UserAddress.class);




        if (obj!=null)
        {
            setuseraddr(obj);

        }

        databaseManager = new DatabaseManager(this).open();

//        dealerCropSubCategory = databaseManager.getAllSubCategoryData(2);

        List<DealerCrop>  dealerCropList = databaseManager.getAllCategoryData();

//        if(databaseManager.isTableEmpty("dealercatdata"))
//        {
//            Toast.makeText(this, "Do nothing", Toast.LENGTH_SHORT).show();
//        }
//        else {
//
//            Toast.makeText(this, "Data exist", Toast.LENGTH_SHORT).show();
//        }
//        if(databaseManager.tableExists("category"))
//        {
//            Toast.makeText(this, "not exist", Toast.LENGTH_SHORT).show();
//        }
//        else {
//
//            Toast.makeText(this, "lun ho", Toast.LENGTH_SHORT).show();
//        }


        Log.e("HTTP", "Main Dealer Crops " + new Gson().toJson(dealerCropList));

        Log.e("HTTP", "Sub Dealer Crops " + new Gson().toJson(dealerCropSubCategory));


        setdealercrops(dealerCropList);
//        setSubCatData(dealerCropSubCategory);

//
//        GetDash();


        RecyclerView.LayoutManager mLayoutManager = new LinearLayoutManager(MainActivity.this, LinearLayoutManager.HORIZONTAL, false);
        binding.listview.setLayoutManager(mLayoutManager);
        binding.listview.setHasFixedSize(true);

//        StaggeredGridLayoutManager layoutManager =
//                new StaggeredGridLayoutManager(
//                        2,
//                        StaggeredGridLayoutManager.VERTICAL);
//
//        binding.viewInstock.setLayoutManager(layoutManager);
//        binding.viewInstock.setHasFixedSize(true);

//        binding.imgLogout.setOnClickListener(v -> new AlertDialog.Builder(MainActivity.this)
//                .setMessage("Are you sure you want to logout?")
//                .setCancelable(false)
//                .setPositiveButton("Yes", (dialog, id) -> {
//                    SharedPreferences settings = getSharedPreferences("shared", Context.MODE_PRIVATE);
//                    settings.edit().clear().apply();
//                    sessionManager.logoutUser();
//                    Intent intent = new Intent(MainActivity.this, SignInActivity.class);
//                    startActivity(intent);
//                    finish();
//                })
//                .setNegativeButton("No", null)
//                .show());


        binding.imgLogout.setOnClickListener(v -> {
            showlogout();
        });



        binding.mysale.setOnClickListener(v -> {
//            SharedPreferences preferences = getSharedPreferences("shared prefer",Context.MODE_PRIVATE);
//            SharedPreferences.Editor editor = preferences.edit();
//            Gson gso = new Gson();
//            String js = preferences.getString("prov", "");
//            List<Province> provinces = (List<Province>) gson.fromJson(js, Province.class);

            Intent intent = new Intent(MainActivity.this, MySaleActivity.class);
//            intent.putExtra("obj", provinces);
            startActivity(intent);
            // finish();
        });


        binding.sync.setOnClickListener(v -> {

            ConnectivityManager connectivityManager = (ConnectivityManager) getSystemService(Context.CONNECTIVITY_SERVICE);
            NetworkInfo networkInfo = connectivityManager.getActiveNetworkInfo();

            if (networkInfo != null && networkInfo.isConnected())
            {
                DatabaseManager databaseManager = new DatabaseManager(this).open();
                recordList = databaseManager.getOrderList();

                if (recordList.size()>0)
                {
                    Toast.makeText(this, "Please complete your pending orders!", Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(MainActivity.this, OderDetailListActivity.class);
                    startActivity(intent);
                }
                else {
//                    databaseManager.clearTable(DatabaseHelper.TABLE_CATEGORY_DATA);
//                    databaseManager.clearTable(DatabaseHelper.TABLE_SUB_CATEGORY_DATA);
//                    databaseManager.close();
                    GetDash();
                }

            } else {
                timer.start();
                syncProgressDialogue.show();
                DatabaseManager databaseManager = new DatabaseManager(this).open();
                List<DealerCrop> dealerCrops = databaseManager.getAllCategoryData();
                setdealercrops(dealerCrops);

            }


        });


        binding.imgMap.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, LocationActivity.class);
            intent.putExtra("addr", (Serializable) obj);
            startActivity(intent);
            // finish();
        });


        binding.lyTotalabsent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, OderDetailListActivity.class);
                startActivity(intent);
            }
        });


        binding.txtCat.setOnClickListener(v -> {
            List<DealerCrop>  list = databaseManager.getAllCategoryData();
            stockadapter(list);

            // finish();
        });


    }

//    private void getDataFromDb() {
//        DatabaseManager databaseManager = new DatabaseManager(this);
//        databaseManager.open();
//        List<DealerCrop> dataList = databaseManager.getAllCategoryData();
//
//        setdealercrops(dataList);
////        databaseManager.close();
//        // Use the dataList for your purpose
//    }


    private void GetDash() {

        dialog.show();
        Call<BaseApiModel<GetDashboardData>> modelCall = ApiHandler.getApiInterface().getdashdata("Bearer " + sessionManager.getToken());
//        Log.e("Tag", "response" + modelCall.toString());
        Log.e(" HTTP ", "Request " + modelCall.request());

        modelCall.enqueue(new Callback<BaseApiModel<GetDashboardData>>() {
            @Override
            public void onResponse(@NonNull Call<BaseApiModel<GetDashboardData>> baseApiModelCall, @NonNull Response<BaseApiModel<GetDashboardData>> response) {

                Log.e(" HTTP ", " Response " + baseApiModelCall.request().toString());

                try {
                    if (response.isSuccessful()) {
                        boolean status = response.body().getData().getSuccess();
                        if (status) {


                            //    getDashboardData = response.body().getData().getResponse();

                            GetDashboardData getMainDashboard = response.body().getData().getData();

                            if (getMainDashboard != null) {
                                getDashboardData = getMainDashboard;


                                setGetDashboardData(getDashboardData);
                                dialog.dismiss();
                                SuccessMsg("Successfully updated!",Toast.LENGTH_SHORT);

                            } else {
                                ErrorMsg(response.message(),Toast.LENGTH_SHORT);
                                dialog.dismiss();
                            }


                        }


                    } else {

                        if (response.code() == 401) {
//                            String msg = "Your session is expired please login again!";
//                            ShowMsg(msg);
                            ErrorMsg(response.message(),Toast.LENGTH_SHORT);
                            Intent intent = new Intent(MainActivity.this, SignInActivity.class);
                            startActivity(intent);
                            dialog.dismiss();
                        } else if (response.code() == 500) {
//                            String msg = response.message();
//                            ShowMsg(msg);
                            ErrorMsg(response.message(),Toast.LENGTH_SHORT);
                            dialog.dismiss();
                        } else {
                            ErrorMsg(response.message(),Toast.LENGTH_SHORT);
                            dialog.dismiss();
                        }


                    }


                } catch (Exception e) {
                    e.printStackTrace();

                    Log.e("Tag", "error=" + e.toString());
                    Toast.makeText(MainActivity.this, "" + e.toString(), Toast.LENGTH_SHORT).show();
                     dialog.dismiss();

                }
            }

            @Override
            public void onFailure(Call<BaseApiModel<GetDashboardData>> call, Throwable t) {
                dialog.dismiss();
                Log.e("Tag", "error" + t.toString());
                Toast.makeText(MainActivity.this, "" + t.toString(), Toast.LENGTH_SHORT).show();
            }
        });


    }

    public void setGetDashboardData(GetDashboardData getDashboardData)
    {
        this.getDashboardData = getDashboardData;
        sessionManager.saveUserName(getDashboardData.getName());
        sessionManager.saveProdin(getDashboardData.getProductIn());
        sessionManager.saveProdout(getDashboardData.getProductOut());

//
        SharedPreferences mPrefs = getSharedPreferences("shared preferences",Context.MODE_PRIVATE);
        SharedPreferences.Editor prefsEditor = mPrefs.edit();
        Gson gson = new Gson();
        String json = gson.toJson(getDashboardData.getUserAddress());
        prefsEditor.putString("useraddr", json);
        prefsEditor.apply();
//
//
//
//
//
//        Log.e("HTTP","userinfo "+ new Gson().toJson(getDashboardData.getUserAddress()));


//        sessionManager.saveHomeAddress(getDashboardData.getUserAddress().getAddress());

//        UserAddress userAddress = getDashboardData.getUserAddress();


        List<DealerCrop>  dealerCropList = new ArrayList<DealerCrop>(getDashboardData.getDealerCrops());

        Log.e("HTTP"," Dealer Crops "+ new Gson().toJson(dealerCropList));


     //   DatabaseManager databaseManager = new DatabaseManager(this).open();
        // databaseManager.insertCategoryData(dealerCropList);
        databaseManager.updateCategoryData(dealerCropList);
//        databaseManager.close();

//        setuseraddr(getDashboardData.getUserAddress());
//        setdealercrops(getDashboardData.getDealerCrops());

        stockadapter(getDashboardData.getDealerCrops());


    }





    private void setuseraddr(UserAddress userAddress) {

        binding.txtName.setText(isEmptyOrValue(sessionManager.getUserName()));
        binding.txtDesg.setText(isEmptyOrValue(userAddress.getAddress()));
        binding.txtProdin.setText(isEmptyOrValue(sessionManager.getprodin().toString()));
        binding.txtProdout.setText(isEmptyOrValue(sessionManager.getprodout().toString()));

    }
//    public boolean isTableEmpty(String tableName)
//    {
//
//        SQLiteDatabase db = this.dbHelper.getReadableDatabase();
//        Cursor cursor = db.rawQuery("SELECT COUNT(*) FROM " + tableName, null);
//        cursor.moveToFirst();
//        int count = cursor.getInt(0);
//        cursor.close();
//        return count == 0;
//    }

    private void setdealercrops(List<DealerCrop> dealerCropList) {
        DealerCropCatAdapter catAdapter = new DealerCropCatAdapter(MainActivity.this, dealerCropList);
        binding.listview.setAdapter(catAdapter);
        catAdapter.notifyDataSetChanged();


        stockadapter(dealerCropList);


        catAdapter.setOnItemClickListener((view, obj, position) -> {

//            TextView itemname=view.findViewById(R.id.txt_cat);
//            View catview = view.findViewById(R.id.cat_view);
//            setSelectedView(itemname,catview);
//
            setUnSelectedView(binding.txtCat, binding.catView);
            dealerCropSubCategory = databaseManager.getAllSubCategoryData(obj.getCropId());
            setSubCatData(dealerCropSubCategory);

        });


    }

    private void stockadapter(List<DealerCrop> dealerCropList) {
        setSelectedView(binding.txtCat, binding.catView);

        CropSubGridAdapter adapter = new CropSubGridAdapter(this, dealerCropList,animation_type);
        binding.viewInstock.setAdapter(adapter);

        adapter.notifyDataSetChanged();

    }


//    private void Callfilterdata(DealerCrop dealerCrop) {
//        dialog.show();
//        Call<BaseApiModel<List<DealerCropSubCategory>>> modelCall = ApiHandler.getApiInterface().getCatitem("Bearer " + sessionManager.getToken(), dealerCrop.getCropId());
//        // Log.e("Tag", "response" + modelCall.toString());
//
//        Log.e(" HTTP ", " Request " + modelCall.request().toString());
//
//        modelCall.enqueue(new Callback<BaseApiModel<List<DealerCropSubCategory>>>() {
//            @Override
//            public void onResponse(Call<BaseApiModel<List<DealerCropSubCategory>>> baseApiModelCall, Response<BaseApiModel<List<DealerCropSubCategory>>> response) {
//
//                Log.e(" HTTP ", " Reponse Data " + response);
//
//                dialog.dismiss();
//                try {
//                    if (response.isSuccessful()) {
//                        boolean status = response.body().getData().getSuccess();
//                        if (status) {
//
//
//                            //    getDashboardData = response.body().getData().getResponse();
//
//                            List<DealerCropSubCategory> subCategory = response.body().getData().getData();
//
//                            if (subCategory != null) {
//                                dealerCropSubCategory = subCategory;
//
//                                setSubCatData(dealerCropSubCategory);
//
//
//                            } else {
//                                ShowMsg("No Data Found Server!");
//
//                            }
//
//
//                        }
//
//
//                    } else {
//
//                        if (response.code() == 401) {
//                            String msg = "Your session is expired please login again!";
//                            ShowMsg(msg);
//                            Intent intent = new Intent(MainActivity.this, SignInActivity.class);
//                            startActivity(intent);
//                            dialog.dismiss();
//                        } else if (response.code() == 500) {
//                            String msg = "Internal server error!";
//                            ShowMsg(msg);
//                            dialog.dismiss();
//                        } else {
//
//                            ShowMsg(response.body().getData().getMessage());
//                            dialog.dismiss();
//                        }
//
//
//                    }
//
//
//                } catch (Exception e) {
//                    e.printStackTrace();
//
//                    Log.e("Tag", "error=" + e.toString());
//                    Toast.makeText(MainActivity.this, "" + e.toString(), Toast.LENGTH_SHORT).show();
//                    // dialog.dismiss();
//
//                }
//            }
//
//            @Override
//            public void onFailure(Call<BaseApiModel<List<DealerCropSubCategory>>> call, Throwable t) {
//                dialog.dismiss();
//                Log.e("Tag", "error" + t.toString());
//                Toast.makeText(MainActivity.this, "" + t.toString(), Toast.LENGTH_SHORT).show();
//            }
//        });
//
//
//    }

    private void setSubCatData(List<DealerCropVariety> dealerCropSubCategory) {

        CropGridAdapter adapter = new CropGridAdapter(MainActivity.this, dealerCropSubCategory,animation_type);
        binding.viewInstock.setAdapter(adapter);
        adapter.notifyDataSetChanged();
    }


    public String isEmptyOrValue(String obj) {
        if (obj == null || obj.isEmpty()) {
            return "--";
        }
//        String[] sp = obj.split("\\.");
        return obj;
    }


    @Override
    protected void onPause() {
        super.onPause();
        if (dialog != null && dialog.isShowing()) {
            dialog.cancel();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (dialog != null && dialog.isShowing()) {
            dialog.dismiss();
        }
    }

    private void setSelectedView(TextView sender, View view) {
        view.setBackgroundColor(UIColors.ColorApp);
        sender.setTextColor(UIColors.ColorApp);
    }

    private void setUnSelectedView(TextView sender, View view) {
        view.setBackgroundColor(getResources().getColor(R.color.textcolor));
        sender.setTextColor(getResources().getColor(R.color.textcolor));
    }

//    public void ShowMsg(String msg) {
//        Toast.makeText(MainActivity.this, "" + msg, Toast.LENGTH_SHORT).show();
//    }


    public void SuccessMsg(String message, int duration) {
        LayoutInflater inflater = getLayoutInflater();
        View layout = inflater.inflate(R.layout.toast_true, findViewById(R.id.custom_toast_container));

        ImageView imageView = layout.findViewById(R.id.imageView);
        imageView.setImageResource(R.drawable.ic_check);

        TextView textView = layout.findViewById(R.id.textView);
        textView.setText(message);

        Toast toast = new Toast(getApplicationContext());
        toast.setDuration(duration);
        toast.setView(layout);
        toast.show();
    }

    public void ErrorMsg(String message, int duration) {
        LayoutInflater inflater = getLayoutInflater();
        View layout = inflater.inflate(R.layout.toast_error, findViewById(R.id.custom_toast_container));

        ImageView imageView = layout.findViewById(R.id.imageView);
        imageView.setImageResource(R.drawable.ic_error);

        TextView textView = layout.findViewById(R.id.textView);
        textView.setText(message);

        Toast toast = new Toast(getApplicationContext());
        toast.setDuration(duration);
        toast.setView(layout);
        toast.show();
    }



    private void showlogout() {


        logoutBinding = DialogLogoutBinding.inflate(getLayoutInflater());

        final Dialog dialog = new Dialog(MainActivity.this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(logoutBinding.getRoot());
        dialog.setCancelable(true);


        WindowManager.LayoutParams lp = new WindowManager.LayoutParams();
        lp.copyFrom(dialog.getWindow().getAttributes());
        lp.width = WindowManager.LayoutParams.MATCH_PARENT;
        lp.height = WindowManager.LayoutParams.WRAP_CONTENT;
        dialog.show();
        dialog.getWindow().setAttributes(lp);

        logoutBinding.btnYes.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SharedPreferences settings = getSharedPreferences("shared", Context.MODE_PRIVATE);
                settings.edit().clear().apply();
                sessionManager.logoutUser();
                Intent intent = new Intent(MainActivity.this, SignInActivity.class);
                startActivity(intent);
                finish();
            }
        });
        logoutBinding.btnCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();

            }
        });

    }


    public boolean isNetworkConnectionAvailable() {
        ConnectivityManager cm =
                (ConnectivityManager) getSystemService(Context.CONNECTIVITY_SERVICE);

        @SuppressLint("MissingPermission") NetworkInfo activeNetwork = cm.getActiveNetworkInfo();
        boolean isConnected = activeNetwork != null &&
                activeNetwork.isConnected();
        if (isConnected) {
            Log.d("Network", "Connected");
            return true;
        } else {
            checkNetworkConnection();
            Log.d("Network", "Not Connected");
            return false;
        }
    }

    public void checkNetworkConnection() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("No internet Connection");
        builder.setMessage("Please turn on internet connection to continue");
        builder.setIcon(android.R.drawable.ic_dialog_alert);
        builder.setNegativeButton("close", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
                finish();
            }
        });
        AlertDialog alertDialog = builder.create();
        alertDialog.show();
    }


    private void transparentStatusAndNavigation() {
        //make full transparent statusBar
        if (Build.VERSION.SDK_INT >= 19 && Build.VERSION.SDK_INT < 21) {
            setWindowFlag(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS, true);
        }
        if (Build.VERSION.SDK_INT >= 19) {
            getWindow().getDecorView().setSystemUiVisibility(
                    View.SYSTEM_UI_FLAG_LAYOUT_STABLE
                            | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
            );
        }
        if (Build.VERSION.SDK_INT >= 21) {
            setWindowFlag(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS, false);
            getWindow().setStatusBarColor(Color.TRANSPARENT);
        }
    }

    private void setWindowFlag(final int bits, boolean on) {
        Window win = getWindow();
        WindowManager.LayoutParams winParams = win.getAttributes();
        if (on) {
            winParams.flags |= bits;
        } else {
            winParams.flags &= ~bits;
        }
        win.setAttributes(winParams);
    }


    private CountDownTimer timer = new CountDownTimer(2000, 2000) {
        @Override
        public void onTick(long millisUntilFinished) {
            // Do nothing
        }

        @Override
        public void onFinish()
        {
            syncProgressDialogue.dismiss();

        }
    };


}