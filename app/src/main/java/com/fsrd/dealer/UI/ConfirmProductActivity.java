package com.fsrd.dealer.UI;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.fsrd.dealer.Adapter.CartAdapter.CartItemListAdapter;
import com.fsrd.dealer.Helper.CartDbHelper;
import com.fsrd.dealer.Helper.DatabaseManager;
import com.fsrd.dealer.Model.CartItem;
import com.fsrd.dealer.Model.CustomProgressDialogue;
import com.fsrd.dealer.Model.GetDash.DealerCrop;
import com.fsrd.dealer.Model.SeedInventory.AddSaleRecord;
import com.fsrd.dealer.Model.SeedInventory.SaleDetails;
import com.fsrd.dealer.Model.UserModel.UserInfo;
import com.fsrd.dealer.R;
import com.fsrd.dealer.Utility.ItemAnimation;
import com.fsrd.dealer.Utility.SessionManager;
import com.fsrd.dealer.databinding.ActivityConfirmProductBinding;

import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class ConfirmProductActivity extends AppCompatActivity {


    ActivityConfirmProductBinding binding;
    public UserInfo userInfo;
    List<CartItem> cartItems= new ArrayList<>();
    List<SaleDetails> saleDetails= new ArrayList<>();


    List<AddSaleRecord> addSaleRecords= new ArrayList<>();

    private int animation_type = ItemAnimation.BOTTOM_UP;

    private RecyclerView.LayoutManager mLayoutManager;
    CartDbHelper cartDbHelper;
    SessionManager sessionManager;
    CustomProgressDialogue dialog;
    private List<DealerCrop> dealerCropList = new ArrayList<>();
    String orderno;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = binding.inflate(getLayoutInflater());
        View view = binding.getRoot();
        setContentView(view);
//        setContentView(R.layout.activity_confirm_product);

      //  isNetworkConnectionAvailable();
        transparentStatusAndNavigation();

        sessionManager = new SessionManager(this);

        dialog = new CustomProgressDialogue(this);
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        dialog.setCanceledOnTouchOutside(false);


        cartDbHelper = new CartDbHelper(this);
        saleDetails = cartDbHelper.getAllItemsInCartSelect();

        cartItems = cartDbHelper.getAllItemsInCart();


        mLayoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
        binding.listview.setLayoutManager(mLayoutManager);
        binding.listview.setHasFixedSize(true);


        setCartitemlist();

        userInfo = (UserInfo) getIntent().getSerializableExtra("userInfo");




        setpresnal();




        AddSaleRecord addSaleRecord=new AddSaleRecord("",null,"",userInfo,saleDetails);


        binding.imgback.setOnClickListener(v -> finish());


        binding.btnEdit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(ConfirmProductActivity.this, MySaleActivity.class);
                intent.putExtra("userInfo", (Serializable) userInfo);
                startActivity(intent);
            }
        });


        binding.txtDate.setText(new SimpleDateFormat("dd-MM-yyyy", Locale.getDefault()).format(new Date()));
        binding.btnPro.setOnClickListener(v -> {

//            AddRecord();



//            addSaleRecords.add(addSaleRecord);

            DatabaseManager databaseManager = new DatabaseManager(this).open();
            // databaseManager.insertCategoryData(dealerCropList);
            databaseManager.insertSaleDataList(addSaleRecord);
//            dealerCropList = databaseManager.getAllCategoryData();
          //  databaseManager.updateCategoryData(dealerCropList);


            cartDbHelper.clearCart();
            databaseManager.close();

           SuccessMsg("Your order Successfully Added!",Toast.LENGTH_SHORT);
         //   Toast.makeText(this, "Your order Successfully Added!", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(ConfirmProductActivity.this, MainActivity.class);
            startActivity(intent);

        });

    }
//    public void showCustomToast(String message, int duration) {
//        LayoutInflater inflater = getLayoutInflater();
//        View layout = inflater.inflate(R.layout.toast_true, findViewById(R.id.custom_toast_container));
//
//        ImageView imageView = layout.findViewById(R.id.imageView);
//        imageView.setImageResource(R.drawable.ic_check);
//
//        TextView textView = layout.findViewById(R.id.textView);
//        textView.setText(message);
//
//        Toast toast = new Toast(getApplicationContext());
//        toast.setDuration(duration);
//        toast.setView(layout);
//        toast.show();
//    }

    private void setCartitemlist()
    {
        CartItemListAdapter adapter = new CartItemListAdapter(getApplicationContext(),cartItems,animation_type);
        binding.listview.setAdapter(adapter);

    }

    private void setpresnal()
    {
        if (userInfo!=null)
        {
            binding.txtName.setText(isEmptyOrValue(userInfo.getFarmerName()));
            binding.txtPhone.setText(isEmptyOrValue(userInfo.getMobileNumber()));
            binding.txtCnic.setText(isEmptyOrValue(userInfo.getCnic()));
            binding.txtHome.setText(isEmptyOrValue(userInfo.getAddress()));
        }
    }


//    private void AddRecord()
//    {
//
//        AddSaleRecord addSaleRecord=new AddSaleRecord("",null,"",userInfo,saleDetails);
//
//        dialog.show();
//        Log.e("HTTP","Cartitem "+ new Gson().toJson(addSaleRecord.getSaleDetails()));
//        Log.e("HTTP","userinfo "+ new Gson().toJson(addSaleRecord.getUserInfos()));
//        Call<BaseApiModel> modelCall = ApiHandler.getApiInterface().addsales("Bearer " + sessionManager.getToken(),addSaleRecord);
////        Log.e("Tag", "response" + modelCall.toString());
//        Log.e(" HTTP ", "Request " + modelCall.request().toString());
//
//
//        modelCall.enqueue(new Callback<BaseApiModel>() {
//            @Override
//            public void onResponse(Call<BaseApiModel> baseApiModelCall, Response<BaseApiModel> response) {
//
//                Log.e(" HTTP ", " Response " + baseApiModelCall.request().toString());
//
//                try {
//                    if (response.isSuccessful()) {
//                        boolean status = response.body().getData().getSuccess();
//                        if (status)
//                        {
//                            String msg = response.body().getData().getMessage();
//                            ShowMsg(msg);
//                            cartDbHelper.clearCart();
//                            Intent intent = new Intent(ConfirmProductActivity.this, ConfirmationScrActivity.class);
//                            startActivity(intent);
//                            dialog.dismiss();
//                        }
//                    } else {
//
//                        if (response.code() == 401) {
//                            String msg = "Your session is expired please login again!";
//                            ShowMsg(msg);
//                            Intent intent = new Intent(ConfirmProductActivity.this, SignInActivity.class);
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
//                    Log.e("error", "error=" + e.toString());
//                    Toast.makeText(ConfirmProductActivity.this, "" + e.toString(), Toast.LENGTH_SHORT).show();
//                     dialog.dismiss();
//
//                }
//            }
//
//            @Override
//            public void onFailure(Call<BaseApiModel> call, Throwable t) {
//                dialog.dismiss();
//                Log.e("Tag", "error" + t.toString());
//                Toast.makeText(ConfirmProductActivity.this, "" + t.toString(), Toast.LENGTH_SHORT).show();
//            }
//        });
//
//
//    }
//
//
//    public void ShowMsg(String msg) {
//        Toast.makeText(ConfirmProductActivity.this, "" + msg, Toast.LENGTH_SHORT).show();
//    }

    public String isEmptyOrValue(String obj) {
        if (obj == null || obj.isEmpty()) {
            return "--";
        }
//        String[] sp = obj.split("\\.");
//        return sp[0];
        return obj;
    }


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

}