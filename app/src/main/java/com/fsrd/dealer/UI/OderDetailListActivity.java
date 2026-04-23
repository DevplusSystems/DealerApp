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
import com.fsrd.dealer.Adapter.Productout.ProductOutHistoryListAdapter;
import com.fsrd.dealer.Adapter.Productout.ProductOutListAdapter;
import com.fsrd.dealer.Helper.DatabaseManager;
import com.fsrd.dealer.Hundler.ApiHandler;
import com.fsrd.dealer.Model.BaseModel.BaseApiModel;
import com.fsrd.dealer.Model.CustomProgressDialogue;
import com.fsrd.dealer.Model.GetDash.HistoryPayLoad;
import com.fsrd.dealer.Model.SeedInventory.AddSaleRecord;
import com.fsrd.dealer.Model.SeedInventory.SaleHistoryRecord;
import com.fsrd.dealer.Model.UIColors;
import com.fsrd.dealer.R;
import com.fsrd.dealer.Utility.ItemAnimation;
import com.fsrd.dealer.Utility.SessionManager;
import com.fsrd.dealer.databinding.ActivityOderDetailListBinding;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class OderDetailListActivity extends AppCompatActivity {


    ActivityOderDetailListBinding binding;
    DatabaseManager databaseManager;
    private List<AddSaleRecord> recordList = new ArrayList<>();

    private int animation_type = ItemAnimation.LEFT_RIGHT;

    SessionManager sessionManager;
    CustomProgressDialogue dialog;
    public AddSaleRecord addSaleRecord;

    private RecyclerView.LayoutManager mLayoutManager;
    private Integer start, limit;
    private Integer type = 0;
    private String orderno;
    private String sort, order;
    private Boolean status = false;

//    int page = 0, limit = 2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = binding.inflate(getLayoutInflater());
        View view = binding.getRoot();
        setContentView(view);
//        setContentView(R.layout.activity_oder_detail_list);

        sessionManager = new SessionManager(this);

        addSaleRecord = new AddSaleRecord();

        dialog = new CustomProgressDialogue(this);
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        dialog.setCanceledOnTouchOutside(false);


        mLayoutManager = new LinearLayoutManager(OderDetailListActivity.this, LinearLayoutManager.VERTICAL, false);
        binding.listview.setLayoutManager(mLayoutManager);
        binding.listview.setHasFixedSize(true);

        databaseManager = new DatabaseManager(this).open();

        recordList = databaseManager.getOrderList();


        if (recordList.size() >= 1) {
            binding.sync.setVisibility(View.GONE);
            binding.lyNotfound.setVisibility(View.GONE);
            binding.listview.setVisibility(View.VISIBLE);
            binding.lyPage.setVisibility(View.VISIBLE);


            setAdapter(recordList);
        } else {
            //  Toast.makeText(this, "null", Toast.LENGTH_SHORT).show();
            binding.lyNotfound.setVisibility(View.VISIBLE);
            binding.listview.setVisibility(View.GONE);
        }


        orderno = (String) getIntent().getSerializableExtra("orderno");
        if (orderno != null) {

        } else {

            orderno = null;
        }


        binding.lyPending.setOnClickListener(v -> {

            type = 0;
            setSelectedView(binding.txtPend);
            setUnSelectedView(binding.txtHisty);
            binding.listview.setVisibility(View.GONE);
            binding.lyNotfound.setVisibility(View.VISIBLE);
            binding.lyPage.setVisibility(View.GONE);
            binding.sync.setVisibility(View.GONE);


            if (recordList.size() >= 1) {
                binding.sync.setVisibility(View.GONE);
                binding.lyNotfound.setVisibility(View.GONE);
                binding.listview.setVisibility(View.VISIBLE);

                setAdapter(recordList);
            } else {
                //  Toast.makeText(this, "null", Toast.LENGTH_SHORT).show();
                binding.lyNotfound.setVisibility(View.VISIBLE);
                binding.listview.setVisibility(View.GONE);
            }


        });

        binding.lyConfr.setOnClickListener(v -> {

            binding.sync.setVisibility(View.VISIBLE);
            status = true;
            setSelectedView(binding.txtHisty);
            setUnSelectedView(binding.txtPend);
            binding.lyNotfound.setVisibility(View.VISIBLE);
            binding.listview.setVisibility(View.GONE);
            binding.lyPage.setVisibility(View.GONE);

            start = 0;
            limit = 10;
            sort = "";
            order = "";
            type = 1;
            gethistory(start, limit, sort, order);
        });

        binding.sync.setOnClickListener(v -> {
            if (status) {
                start = 0;
                limit = 10;
                sort = "";
                order = "";
                type = 1;
                gethistory(start, limit, sort, order);
            }

        });

//        // adding on scroll change listener method for our nested scroll view.
//        binding.n.setOnScrollChangeListener(new NestedScrollView.OnScrollChangeListener() {
//            @Override
//            public void onScrollChange(NestedScrollView v, int scrollX, int scrollY, int oldScrollX, int oldScrollY) {
//                // on scroll change we are checking when users scroll as bottom.
//                if (scrollY == v.getChildAt(0).getMeasuredHeight() - v.getMeasuredHeight()) {
//                    // in this method we are incrementing page number,
//                    // making progress bar visible and calling get data method.
//                    page++;
//                    loadingPB.setVisibility(View.VISIBLE);
//                    getDataFromAPI(page, limit);
//                }
//            }
//        });


//        if(databaseManager.isTableEmpty("saledetail"))
//        {
//            Toast.makeText(this, "Do nothing", Toast.LENGTH_SHORT).show();
//        }
//        else {
//
//            Toast.makeText(this, " exist", Toast.LENGTH_SHORT).show();
//        }
//        if(databaseManager.isTableEmpty("farmer"))
//        {
//            Toast.makeText(this, "Do nothing", Toast.LENGTH_SHORT).show();
//        }
//        else {
//
//            Toast.makeText(this, "Data exist", Toast.LENGTH_SHORT).show();
//        }
//        if(databaseManager.tableExists("farmer"))
//        {
//            Toast.makeText(this, "not exist", Toast.LENGTH_SHORT).show();
//        }
//        else {
//
//            Toast.makeText(this, "lun ho", Toast.LENGTH_SHORT).show();
//        }


        Log.e("HTTP", " SaleRecords " + new Gson().toJson(recordList));
//
//        Log.e("HTTP", "Sub Dealer Crops " + new Gson().toJson(dealerCropSubCategory));


        transparentStatusAndNavigation();

        binding.imgback.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
               finish();
            }
        });

        binding.lyNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if(type==1)
                {
                start = start + 10;
                limit = 10;
                sort = "";
                order = "";
                type = 1;
                gethistory(start, limit, sort, order);
                // gethistory();

                }
                else {

                }


            }
        });
        binding.lyPrev.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {


                if(type==1) {
                    start = start - 10;
                    limit = 10;
                    sort = "";
                    order = "";
                    type = 1;
                    gethistory(start, limit, sort, order);

                }
                else {



                }

            }
        });


    }

    public void gethistory(Integer start, Integer limit, String sort, String order) {
        HistoryPayLoad historyPayLoad = new HistoryPayLoad(start, limit, sort, order);
        dialog.show();
        Call<BaseApiModel<SaleHistoryRecord>> modelCall = ApiHandler.getApiInterface().getsales("Bearer " + sessionManager.getToken(), historyPayLoad);
        Log.e(" HTTP Request", " " + modelCall.request().toString());

        modelCall.enqueue(new Callback<BaseApiModel<SaleHistoryRecord>>() {
            @Override
            public void onResponse(Call<BaseApiModel<SaleHistoryRecord>> baseApiModelCall, Response<BaseApiModel<SaleHistoryRecord>> response) {
//                Log.e(" HTTP Response Body", " " + response.body().toString());
                try {
                    if (response.isSuccessful()) {
                        boolean status = response.body().getData().getSuccess();
                        if (status)
                        {
//                            String msg = response.body().getData().getMessage();
//                            ShowMsg(msg);

                            SaleHistoryRecord addSaleRecords = response.body().getData().getData();

                            if (addSaleRecords != null) {
                                binding.lyNotfound.setVisibility(View.GONE);
                                binding.listview.setVisibility(View.VISIBLE);

                                setAdapter(addSaleRecords.getAddSaleRecords());

                            }

                            // databaseManager.removeItemFromlist(saleRecord.getUserInfos().getOrderno());
//                            Intent intent = new Intent(OderDetailListActivity.this, ConfirmationScrActivity.class);
//                            startActivity(intent);
                            dialog.dismiss();
                        } else {
                            String msg = response.body().getData().getMessage();
                            ErrorMsg(msg,Toast.LENGTH_SHORT);
                            dialog.dismiss();
                        }
                    } else {

                        if (response.code() == 401) {
                            String msg = "Your session is expired please login again!";
                            ErrorMsg(msg,Toast.LENGTH_SHORT);
                            Intent intent = new Intent(OderDetailListActivity.this, SignInActivity.class);
                            startActivity(intent);
                            dialog.dismiss();
                        } else if (response.code() == 500)
                        {
                            String msg = response.message();
                            ErrorMsg(msg,Toast.LENGTH_SHORT);
                            dialog.dismiss();
                        }
                        else
                        {
                          //  ShowMsg(response.body().getData().getMessage());
                            ErrorMsg(response.body().getData().getMessage(),Toast.LENGTH_SHORT);
                            dialog.dismiss();
                        }


                    }


                } catch (Exception e) {
                    e.printStackTrace();
                    Log.e("error", "error=" + e.toString());
                    Toast.makeText(OderDetailListActivity.this, "" + e.toString(), Toast.LENGTH_SHORT).show();
                    dialog.dismiss();

                }
            }

            @Override
            public void onFailure(Call<BaseApiModel<SaleHistoryRecord>> call, Throwable t) {
                dialog.dismiss();
                Log.e("Tag", "error" + t.toString());
                Toast.makeText(OderDetailListActivity.this, "" + t.toString(), Toast.LENGTH_SHORT).show();
            }
        });


    }

    private void setAdapter(List<AddSaleRecord> recordList) {





        if (type == 0)
        {
//           start=0;
//            limit=recordList.size();
//            Integer tPAge = start + limit;
//            Integer cPAge = start;
//
//            binding.txtTpage.setText(cPAge.toString() + "/" + tPAge.toString());
//
//
//
//            if (start < 10) {
//                binding.lyPrev.setVisibility(View.GONE);
//            } else {
//                binding.lyPrev.setVisibility(View.VISIBLE);
//            }


            binding.lyPage.setVisibility(View.GONE);

            ProductOutListAdapter adapter = new ProductOutListAdapter(recordList, animation_type);
            binding.listview.setAdapter(adapter);

            adapter.setOnItemClickListener((view, obj, position) -> {

//            databaseManager.clearCart();
//            databaseManager.clearCartvalues();

                Intent intent = new Intent(OderDetailListActivity.this, OrderSaleScreenActivity.class);
                intent.putExtra("items", (Serializable) obj);
                intent.putExtra("orderno", (String) obj.getOrderNumber());
                intent.putExtra("userinfo", (Serializable) obj.getUserInfos());
                intent.putExtra("type", type);
                startActivity(intent);


            });

        } else {

            Log.e("HTTP", " Record History " + new Gson().toJson(recordList));
            if (recordList.size()>0)
            {

                binding.lyPage.setVisibility(View.VISIBLE);

                if (start>1)
                {
                    binding.lyNext.setVisibility(View.VISIBLE);
                }
                if (start < 10) {
                    binding.lyPrev.setVisibility(View.GONE);
                } else {
                    binding.lyPrev.setVisibility(View.VISIBLE);
                }

                Integer tPAge = start + limit;
                Integer cPAge = start;

                binding.txtTpage.setText(cPAge.toString() + "/" + tPAge.toString());


                ProductOutHistoryListAdapter adapter = new ProductOutHistoryListAdapter(recordList, animation_type);
                binding.listview.setAdapter(adapter);

                adapter.setOnItemClickListener((view, obj, position) -> {

//            databaseManager.clearCart();
//            databaseManager.clearCartvalues();

                    Intent intent = new Intent(OderDetailListActivity.this, OrderSaleScreenActivity.class);
                    intent.putExtra("items", (Serializable) obj);
                    intent.putExtra("orderno", (String) obj.getOrderNumber());
                    intent.putExtra("userinfo", (Serializable) obj.getUserInfos());
                    intent.putExtra("type", type);
                    startActivity(intent);


                });


            }
            else {

                binding.lyPage.setVisibility(View.VISIBLE);
                if (start < 10)
                {
                    binding.lyPrev.setVisibility(View.GONE);
                } else {
                    binding.lyPrev.setVisibility(View.VISIBLE);
                }

                Integer tPAge = start + limit;
                Integer cPAge = start;

                binding.txtTpage.setText(cPAge.toString() + "/" + tPAge.toString());

                binding.lyNotfound.setVisibility(View.VISIBLE);
                binding.listview.setVisibility(View.GONE);
                binding.lyNext.setVisibility(View.GONE);

            }
        }
    }

//    public void ShowMsg(String msg) {
//        Toast.makeText(OderDetailListActivity.this, "" + msg, Toast.LENGTH_SHORT).show();
//    }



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


    private void setSelectedView(TextView sender) {
//        view.setBackgroundColor(UIColors.ColorApp);
        sender.setTextColor(UIColors.blackColor);
    }

    private void setUnSelectedView(TextView sender) {
//        view.setBackgroundColor(getResources().getColor(R.color.textcolor));
        sender.setTextColor(getResources().getColor(R.color.textcolor));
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