package com.fsrd.dealer.UI;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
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

import com.google.gson.Gson;
import com.fsrd.dealer.Adapter.Productout.ProductConfirmSaleListAdapter;
import com.fsrd.dealer.Adapter.Productout.ProductHistoryConfirmSaleAdapter;
import com.fsrd.dealer.Helper.DatabaseManager;
import com.fsrd.dealer.Hundler.ApiHandler;
import com.fsrd.dealer.Model.BaseModel.BaseApiModel;
import com.fsrd.dealer.Model.CartItem;
import com.fsrd.dealer.Model.CustomProgressDialogue;
import com.fsrd.dealer.Model.SeedInventory.AddSaleRecord;
import com.fsrd.dealer.Model.SeedInventory.SaleDetails;
import com.fsrd.dealer.Model.UserModel.UserInfo;
import com.fsrd.dealer.R;
import com.fsrd.dealer.Utility.ItemAnimation;
import com.fsrd.dealer.Utility.SessionManager;
import com.fsrd.dealer.databinding.ActivityOrderSaleScreenBinding;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class OrderSaleScreenActivity extends AppCompatActivity {


    ActivityOrderSaleScreenBinding binding;
    UserInfo userInfo = new UserInfo();
    List<CartItem> cartItems = new ArrayList<>();
    List<SaleDetails> saleDetails = new ArrayList<>();

    List<AddSaleRecord> addSaleRecords = new ArrayList<>();
    public AddSaleRecord addSaleRecord = new AddSaleRecord();

    private RecyclerView.LayoutManager mLayoutManager;
    DatabaseManager databaseManager;
    SessionManager sessionManager;
    CustomProgressDialogue dialog;
    private Integer type = 0;
    private String orderno = null;

    private int animation_type = ItemAnimation.BOTTOM_UP;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = binding.inflate(getLayoutInflater());
        View view = binding.getRoot();
        setContentView(view);
//        setContentView(R.layout.activity_order_sale_screen);

        transparentStatusAndNavigation();
        sessionManager = new SessionManager(this);

        databaseManager = new DatabaseManager(this).open();

        binding.imgback.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
//                Intent intent = new Intent(OrderSaleScreenActivity.this, OderDetailListActivity.class);
//                startActivity(intent);
                finish();
            }
        });

        type = (Integer) getIntent().getSerializableExtra("type");
        orderno = (String) getIntent().getSerializableExtra("orderno");


        if (type == 1) {
            binding.btnPro.setVisibility(View.GONE);
            binding.btnDelet.setVisibility(View.GONE);
        } else {
            binding.btnPro.setVisibility(View.VISIBLE);
            binding.btnDelet.setVisibility(View.VISIBLE);
        }

        mLayoutManager = new LinearLayoutManager(OrderSaleScreenActivity.this, LinearLayoutManager.VERTICAL, false);
        binding.listview.setLayoutManager(mLayoutManager);
        binding.listview.setHasFixedSize(true);


//       List<SaleDetails> items = (List<SaleDetails>) getIntent().getSerializableExtra("items");

        addSaleRecord = (AddSaleRecord) getIntent().getSerializableExtra("items");

        UserInfo userInfo = (UserInfo) getIntent().getSerializableExtra("userinfo");

        if (userInfo != null) {

            setuserinfo(userInfo);
        }


        setAdapter(addSaleRecord.getSaleDetails());


        binding.btnPro.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AddRecord(addSaleRecord);
            }
        });
//
        binding.btnDelet.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                databaseManager.deleteItem(addSaleRecord.getUserInfos().getOrderno());

                Intent intent = new Intent(OrderSaleScreenActivity.this, OderDetailListActivity.class);
                startActivity(intent);
            }
        });


    }

    private void setuserinfo(UserInfo userInfo) {

        binding.txtName.setText(setEmptyOrValue(userInfo.getFarmerName()));
        binding.txtCnic.setText(setEmptyOrValue(userInfo.getCnic()));
        binding.txtPhone.setText(setEmptyOrValue(userInfo.getMobileNumber()));
        binding.txtCompydetails.setText(setEmptyOrValue(userInfo.getAddress()));

        binding.txtTrackno.setText(setEmptyOrValue(orderno));
        if (userInfo.getOrderno() != null) {
            binding.txtTrackno.setText(userInfo.getOrderno());

        } else if (orderno != null) {
            binding.txtTrackno.setText(orderno);

        } else {
            binding.txtTrackno.setText(setEmptyOrValue(userInfo.getOrderno()));

        }

    }

    private void setAdapter(List<SaleDetails> recordList) {


        if (type == 1)
        {
            ProductHistoryConfirmSaleAdapter adapter = new ProductHistoryConfirmSaleAdapter(getApplicationContext(), recordList,animation_type);
            binding.listview.setAdapter(adapter);
//            adapter.setOnItemClickListener(new ProductHistoryConfirmSaleAdapter.OnItemClickListener() {
//                @Override
//                public void onItemClick(View view, SaleDetails saleDetails, int position) {
//                    adapter.removeCartItem(saleDetails);
//                    adapter.notifyDataSetChanged();
////                if (adapter.getItemCount()<1)
////                {
////                }
//                }
//            });

        } else {
            ProductConfirmSaleListAdapter adapter = new ProductConfirmSaleListAdapter(getApplicationContext(), recordList,animation_type);
            binding.listview.setAdapter(adapter);
            adapter.setOnItemClickListener(new ProductConfirmSaleListAdapter.OnItemClickListener() {
                @Override
                public void onItemClick(View view, SaleDetails saleDetails, int position) {
                    adapter.removeCartItem(saleDetails);
                    adapter.notifyDataSetChanged();
//                if (adapter.getItemCount()<1)
//                {
//                }
                }
            });
        }


    }

    public void AddRecord(AddSaleRecord items) {
        CustomProgressDialogue dialog = new CustomProgressDialogue(OrderSaleScreenActivity.this);
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        dialog.setCanceledOnTouchOutside(false);
        dialog.show();

        AddSaleRecord saleRecord = new AddSaleRecord(items.getUserInfos().getOrderno(), null, "", items.getUserInfos(), items.getSaleDetails());


        Log.e("HTTP", "Cartitem " + new Gson().toJson(saleRecord.getSaleDetails()));
        Log.e("HTTP", "userinfo " + new Gson().toJson(saleRecord.getUserInfos()));

        Call<BaseApiModel> modelCall = ApiHandler.getApiInterface().addsales("Bearer " + sessionManager.getToken(), saleRecord);
        Log.e("HTTP", " Request " + new Gson().toJson(saleRecord));

        modelCall.enqueue(new Callback<BaseApiModel>() {
            @Override
            public void onResponse(Call<BaseApiModel> baseApiModelCall, Response<BaseApiModel> response) {

                try {
                    if (response.isSuccessful()) {
                        boolean status = response.body().getData().getSuccess();
                        if (status) {

                            String msg = response.body().getData().getMessage();
                            //  ShowMsg(msg);

                            SuccessMsg(msg, Toast.LENGTH_SHORT);
                            databaseManager.deleteItem(items.getUserInfos().getOrderno());
                            Intent intent = new Intent(OrderSaleScreenActivity.this, ConfirmationScrActivity.class);
                            //  intent.putExtra("orderno", saleRecord.getOrderNumber());
                            startActivity(intent);
                            dialog.dismiss();
                        } else {

                            String msg = response.body().getData().getMessage();
                            //  ShowMsg(msg);
                            ErrorMsg(msg, Toast.LENGTH_SHORT);

                            dialog.dismiss();
                        }
                    } else {

                        if (response.code() == 401) {
                            String msg = "Your session is expired please login again!";
                            //   ShowMsg(msg);
                            ErrorMsg(msg, Toast.LENGTH_SHORT);
                            Intent intent = new Intent(OrderSaleScreenActivity.this, SignInActivity.class);
                            startActivity(intent);
                            dialog.dismiss();
                        } else if (response.code() == 500) {
                            String msg = "Internal server error!";
                            //  ShowMsg(msg);
                            ErrorMsg(msg, Toast.LENGTH_SHORT);
                            dialog.dismiss();
                        } else {

                            ShowMsg(response.body().getData().getMessage());
                            dialog.dismiss();
                        }


                    }


                } catch (Exception e) {
                    e.printStackTrace();

                    Log.e("error", "error=" + e.toString());
                    Toast.makeText(OrderSaleScreenActivity.this, "" + e.toString(), Toast.LENGTH_SHORT).show();
                    dialog.dismiss();

                }
            }

            @Override
            public void onFailure(Call<BaseApiModel> call, Throwable t) {
                dialog.dismiss();
                Log.e("Tag", "error" + t.toString());
                Toast.makeText(OrderSaleScreenActivity.this, "" + t.toString(), Toast.LENGTH_SHORT).show();
            }
        });


    }


    public void ShowMsg(String msg) {
        Toast.makeText(OrderSaleScreenActivity.this, "" + msg, Toast.LENGTH_SHORT).show();
    }

    public String setEmptyOrValue(String obj) {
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
