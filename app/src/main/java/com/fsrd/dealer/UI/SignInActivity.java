package com.fsrd.dealer.UI;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Bundle;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.fsrd.dealer.Helper.DatabaseHelper;
import com.fsrd.dealer.Helper.DatabaseManager;
import com.fsrd.dealer.Hundler.ApiHandler;
import com.fsrd.dealer.Model.BaseModel.BaseApiModel;
import com.fsrd.dealer.Model.CustomProgressDialogue;
import com.fsrd.dealer.Model.GetDash.DealerCrop;
import com.fsrd.dealer.Model.GetDash.DealerCropSubCategory;
import com.fsrd.dealer.Model.GetDash.GetDashboardData;
import com.fsrd.dealer.Model.GetDash.Province;
import com.fsrd.dealer.Model.Userlogin.Userdata;
import com.fsrd.dealer.R;
import com.fsrd.dealer.Services.SharedPrefApi;
import com.fsrd.dealer.Utility.SessionManager;
import com.fsrd.dealer.databinding.ActivitySignInBinding;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class SignInActivity extends AppCompatActivity {


    ActivitySignInBinding binding;


    SessionManager sessionManager;
    List<Province> provinces=new ArrayList<>();

    String semail, spassword,access_token;

    private GetDashboardData getDashboardData;





    private List<DealerCropSubCategory> dealerCropSubCategory = new ArrayList<>();
    private List<DealerCrop> dealerCropList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = binding.inflate(getLayoutInflater());
        View view = binding.getRoot();
        setContentView(view);
//        setContentView(R.layout.activity_sign_in);






        isNetworkConnectionAvailable();

        transparentStatusAndNavigation();


        InitializeUI();
    }


    private void InitializeUI()
    {
        sessionManager = new SessionManager(SignInActivity.this);




        binding.btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (binding.etemail.getText().toString().isEmpty()) {
                    // editText is empty
                    binding.etemail.setError("The item cannot be empty ");
                    //  Toast.makeText(getActivity(), "Please enter the value", Toast.LENGTH_SHORT).show();
                }
                if (binding.etpassword.getText().toString().isEmpty()) {
                    // editText is empty
                    binding.etpassword.setError("The item cannot be empty ");
                    //  Toast.makeText(getActivity(), "Please enter the value", Toast.LENGTH_SHORT).show();
                } else {
                    semail = binding.etemail.getText().toString().trim();

                    spassword = binding.etpassword.getText().toString().trim();


                    UserLogin();



                }


            }
        });
    }


    public void UserLogin() {
        try {
            CustomProgressDialogue dialog = new CustomProgressDialogue(SignInActivity.this);
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            dialog.setCanceledOnTouchOutside(false);
            dialog.show();

            Call<BaseApiModel<Userdata>> modelCall = ApiHandler.getApiInterface().getUser(ApiMapJson());
            Log.e(" HTTP ", "Request " + modelCall.request().toString());
            modelCall.enqueue(new Callback<BaseApiModel<Userdata>>() {
                @Override
                public void onResponse(Call<BaseApiModel<Userdata>> modelCall, Response<BaseApiModel<Userdata>> response) {

                    try {

                        if (response.isSuccessful()) {


//                            assert response.body() != null;
                            boolean status = response.body().getData().getSuccess();
                            if (status)
                            {
                                access_token = response.body().getData().getData().getAccessToken();
                                GetDash(access_token);

                                dialog.dismiss();

                            }
                            else
                            {
                                String msg= "User are unauthorized please login again!";
                                ErrorMsg(msg,Toast.LENGTH_SHORT);
                                dialog.dismiss();
                            }



                        } else
                        {
                            if (response.code() == 401) {
                                String msg = "Your session is expired please login again!";
                                ErrorMsg(msg,Toast.LENGTH_SHORT);
//                                ShowMsg(msg);
                                dialog.dismiss();
                            } else if (response.code() == 500) {
//                                String msg= "Internal server error!";
                                ErrorMsg(response.message(),Toast.LENGTH_SHORT);
//                                ShowMsg(msg);
                                dialog.dismiss();
                            } else {

                             //   ShowMsg(response.body().getData().getMessage());
                                ErrorMsg(response.message(),Toast.LENGTH_SHORT);
                                dialog.dismiss();
                            }


                        }


                    } catch (Exception e) {
                        e.printStackTrace();
                        try {
                            Log.e("Tag", "error=" + e.toString());
                            Toast.makeText(SignInActivity.this, "" + e, Toast.LENGTH_SHORT).show();
                            dialog.dismiss();
                        } catch (Resources.NotFoundException e1) {
                            e1.printStackTrace();
                        }

                    }
                }


                @Override
                public void onFailure(Call<BaseApiModel<Userdata>> call, Throwable t) {
                    try {
                        Log.e("Tag", "error" + t.toString());
                        Toast.makeText(SignInActivity.this, "" + t, Toast.LENGTH_SHORT).show();
                        dialog.dismiss();
                    } catch (Resources.NotFoundException e) {
                        e.printStackTrace();
                    }

                }


            });


        } catch (Resources.NotFoundException e) {
            e.printStackTrace();
        }
    }


    private JsonObject ApiMapJson() {

        JsonObject gsonObject = new JsonObject();
        try {
            JSONObject jsonObj_ = new JSONObject();
//            jsonObj_.put("username", "hammad@gmail.com");
//            jsonObj_.put("password", "Hammad1234");

//            "username": "JamilAhmad703@dealer.com",
//                    "password": "JamilAhmad703"

            jsonObj_.put("username", semail);
            jsonObj_.put("password", spassword);

            JsonParser jsonParser = new JsonParser();
            gsonObject = (JsonObject) jsonParser.parse(jsonObj_.toString());

            //print parameter
            Log.e("MY gson.JSON:  ", "AS PARAMETER  " + gsonObject);

        } catch (JSONException e) {
            e.printStackTrace();
        }

        return gsonObject;
    }





    private void GetDash(String access_token)
    {
        CustomProgressDialogue dialog = new CustomProgressDialogue(SignInActivity.this);
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        dialog.setCanceledOnTouchOutside(false);
        dialog.show();

        Call<BaseApiModel<GetDashboardData>> modelCall = ApiHandler.getApiInterface().getdashdata("Bearer " + access_token);
//        Log.e("Tag", "response" + modelCall.toString());
        Log.e(" HTTP ", "Request " + modelCall.request());

        modelCall.enqueue(new Callback<BaseApiModel<GetDashboardData>>() {
            @Override
            public void onResponse(@NonNull Call<BaseApiModel<GetDashboardData>> baseApiModelCall, @NonNull Response<BaseApiModel<GetDashboardData>> response) {

                try {
                    if (response.isSuccessful())
                    {
                        boolean status = response.body().getData().getSuccess();
                        if (status)
                        {
                            //    getDashboardData = response.body().getData().getResponse();
                            GetDashboardData getMainDashboard = response.body().getData().getData();
                            if (getMainDashboard != null)
                            {
                                getDashboardData = getMainDashboard;
                                sessionManager.createLoginSession(SignInActivity.this.access_token);
                                sessionManager.saveToken(SignInActivity.this.access_token);
                                setGetDashboardData(getDashboardData);
                                GetProv();
                                dialog.dismiss();
                            }
                            else
                            {
                                String msg="No Data Found Server!";
                                ErrorMsg(msg,Toast.LENGTH_SHORT);
                                dialog.dismiss();
                            }


                        }
                        else
                        {
                           // String msg="Internal server error!";
                            ErrorMsg(response.message(),Toast.LENGTH_SHORT);
                            dialog.dismiss();
                        }


                    } else {

                        if (response.code() == 401) {
                            String msg = "Your session is expired please login again!";
                            ErrorMsg(msg,Toast.LENGTH_SHORT);
                          //  ShowMsg(msg);
                            Intent intent = new Intent(SignInActivity.this, SignInActivity.class);
                            startActivity(intent);
                            dialog.dismiss();
                        } else if (response.code() == 500) {
                           // String msg = "Internal server error!";
                            ErrorMsg(response.message(),Toast.LENGTH_SHORT);
                           // ShowMsg(msg);
                            dialog.dismiss();
                        } else {

                          //  ShowMsg(response.body().getData().getMessage());
                            ErrorMsg(response.message(),Toast.LENGTH_SHORT);
                            dialog.dismiss();
                        }


                    }


                } catch (Exception e) {
                    e.printStackTrace();

                    Log.e("Tag", "error=" + e.toString());
                    Toast.makeText(SignInActivity.this, "" + e.toString(), Toast.LENGTH_SHORT).show();
                     dialog.dismiss();

                }
            }

            @Override
            public void onFailure(Call<BaseApiModel<GetDashboardData>> call, Throwable t) {
                dialog.dismiss();
                Log.e("Tag", "error" + t.toString());
                Toast.makeText(SignInActivity.this, "" + t.toString(), Toast.LENGTH_SHORT).show();
            }
        });


    }
    public void setGetDashboardData(GetDashboardData getDashboardData)
    {
        this.getDashboardData = getDashboardData;
        sessionManager.saveUserName(getDashboardData.getName());
        sessionManager.saveProdin(getDashboardData.getProductIn());
        sessionManager.saveProdout(getDashboardData.getProductOut());


        SharedPreferences mPrefs = getSharedPreferences("shared preferences",Context.MODE_PRIVATE);
        SharedPreferences.Editor prefsEditor = mPrefs.edit();
        Gson gson = new Gson();
        String json = gson.toJson(getDashboardData.getUserAddress());
        prefsEditor.putString("useraddr", json);
        prefsEditor.apply();





        Log.e("HTTP","userinfo "+ new Gson().toJson(getDashboardData.getUserAddress()));


//        sessionManager.saveHomeAddress(getDashboardData.getUserAddress().getAddress());

//        UserAddress userAddress = getDashboardData.getUserAddress();


        dealerCropList = new ArrayList<DealerCrop>(getDashboardData.getDealerCrops());

        Log.e("HTTP"," Dealer Crops "+ new Gson().toJson(dealerCropList));


        DatabaseManager databaseManager = new DatabaseManager(this).open();

//        List<DealerCrop> list=databaseManager.getAllCategoryData();
//        if (list.size()>0)
//        {
//            databaseManager.updateCategoryData(dealerCropList);
//            databaseManager.close();
//        }
//        else {
        databaseManager.clearTable(DatabaseHelper.TABLE_CATEGORY_DATA);
        databaseManager.clearTable(DatabaseHelper.TABLE_SUB_CATEGORY_DATA);
//        databaseManager.close();
        DatabaseManager database = new DatabaseManager(this).open();
       // databaseManager.insertCategoryData(dealerCropList);
        database.insertDataList(dealerCropList);


//        }

    }



    private void GetProv()
    {
        CustomProgressDialogue progressDialogue = new CustomProgressDialogue(SignInActivity.this);
        progressDialogue.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        progressDialogue.setCanceledOnTouchOutside(false);
        progressDialogue.show();

        Call<BaseApiModel<List<Province>>> modelCall = ApiHandler.getApiInterface().getprov("Bearer " + sessionManager.getToken());
//        Log.e("Tag", "response" + modelCall.toString());
        Log.e(" HTTP ", "Request " + modelCall.request().toString());

        modelCall.enqueue(new Callback<BaseApiModel<List<Province>>>() {
            @Override
            public void onResponse(Call<BaseApiModel<List<Province>>> baseApiModelCall, Response<BaseApiModel<List<Province>>> response) {
                try {
                    if (response.isSuccessful()) {
                        boolean status = response.body().getData().getSuccess();
                        if (status)
                        {
                            List<Province> provinceList= response.body().getData().getData();
                            if (provinceList != null)
                            {
                                provinces = provinceList;
                                SharedPrefApi sharedPrefApi =new SharedPrefApi(SignInActivity.this,new Gson());
                                sharedPrefApi.putList("prov",provinces);
//                                setProvinces(provinces);
                                progressDialogue.dismiss();
                                Intent intent = new Intent(SignInActivity.this, MainActivity.class);
                                startActivity(intent);
                                finish();

                            }
                            else
                            {
                                String msg="No Data Found Server!";
                                ErrorMsg(msg,Toast.LENGTH_SHORT);
                                progressDialogue.dismiss();
                            }

                        }
                        else
                        {
                            String msg="Internal server error!";
                            ErrorMsg(msg,Toast.LENGTH_SHORT);
                            progressDialogue.dismiss();
                        }

                    } else {
                        if (response.code() == 401) {
                            String msg = "Your session is expired please login again!";
                            ErrorMsg(msg,Toast.LENGTH_SHORT);
//                            ShowMsg(msg);
                            Intent intent = new Intent(SignInActivity.this, SignInActivity.class);
                            startActivity(intent);
                            progressDialogue.dismiss();
                        } else if (response.code() == 500) {
                            String msg = "Internal server error!";
                            ErrorMsg(msg,Toast.LENGTH_SHORT);
//                            ShowMsg(msg);
                            progressDialogue.dismiss();
                        } else {

                          //  ShowMsg(response.body().getData().getMessage());
                            ErrorMsg(response.message(),Toast.LENGTH_SHORT);
                            progressDialogue.dismiss();
                        }


                    }


                } catch (Exception e) {
                    e.printStackTrace();

                    Log.e("Tag", "error=" + e.toString());
                    Toast.makeText(SignInActivity.this, "" + e.toString(), Toast.LENGTH_SHORT).show();
                    // dialog.dismiss();

                }
            }

            @Override
            public void onFailure(Call<BaseApiModel<List<Province>>> call, Throwable t) {
                progressDialogue.dismiss();
                Log.e("Tag", "error" + t.toString());
                Toast.makeText(SignInActivity.this, "" + t.toString(), Toast.LENGTH_SHORT).show();
            }
        });




    }
    public void setProvinces(List<Province> provinces) {
        this.provinces = provinces;
      //  saveListInLocal(provinces,"prov");


//        SharedPreferences preferences = getSharedPreferences("shared prefer",Context.MODE_PRIVATE);
//        SharedPreferences.Editor editor = preferences.edit();
//        Gson gso = new Gson();
//        String js = gso.toJson(provinces);
//        editor.putString("prov", js);
//        editor.apply();



    }
//
//    public void ShowMsg(String msg) {
//        Toast.makeText(SignInActivity.this, "" + msg, Toast.LENGTH_SHORT).show();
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
    public boolean isNetworkConnectionAvailable() {
        ConnectivityManager cm =
                (ConnectivityManager) getSystemService(Context.CONNECTIVITY_SERVICE);

        NetworkInfo activeNetwork = cm.getActiveNetworkInfo();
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

    public void checkNetworkConnection()
    {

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


    public void ShowHidePass(View view) {
        if (view.getId() == R.id.show_pass_btn) {
            if (binding.etpassword.getTransformationMethod().equals(PasswordTransformationMethod.getInstance())) {
                ((ImageView) (view)).setImageResource(R.drawable.ic_visibility_off);
                //Show Password
                binding.etpassword.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
            } else {
                ((ImageView) (view)).setImageResource(R.drawable.ic_visibility);
                //Hide Password
                binding.etpassword.setTransformationMethod(PasswordTransformationMethod.getInstance());
            }
        }

    }

}