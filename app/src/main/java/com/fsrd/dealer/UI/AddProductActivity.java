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

import com.google.gson.Gson;
import com.fsrd.dealer.Adapter.ProductSeacrhitem.ProductSeacrhItemAdapter;
import com.fsrd.dealer.Helper.CartDbHelper;
import com.fsrd.dealer.Helper.DatabaseManager;
import com.fsrd.dealer.Hundler.ApiHandler;
import com.fsrd.dealer.Model.BaseModel.BaseApiModel;
import com.fsrd.dealer.Model.CartItem;
import com.fsrd.dealer.Model.CustomProgressDialogue;
import com.fsrd.dealer.Model.GetDash.DealerCrop;
import com.fsrd.dealer.Model.GetDash.DealerCropVariety;
import com.fsrd.dealer.Model.UserModel.UserInfo;
import com.fsrd.dealer.R;
import com.fsrd.dealer.Utility.SessionManager;
import com.fsrd.dealer.databinding.ActivityAddProductBinding;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AddProductActivity extends AppCompatActivity {


    ActivityAddProductBinding binding;

    SessionManager sessionManager;
    CustomProgressDialogue dialog;
    CartDbHelper cartDbHelper;
    public UserInfo userInfo;
    List<CartItem> searchItemLists = new ArrayList<>();
    private RecyclerView.LayoutManager mLayoutManager;

    DatabaseManager databaseManager;
    private List<DealerCropVariety> dealerCropSubCategory = new ArrayList<>();

    private List<DealerCrop> dealerCropList = new ArrayList<>();
    private List<DealerCrop> tempProductList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
//        setContentView(R.layout.activity_add_product);
        binding = binding.inflate(getLayoutInflater());
        View view = binding.getRoot();
        setContentView(view);

        sessionManager = new SessionManager(this);
        dialog = new CustomProgressDialogue(this);
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        dialog.setCanceledOnTouchOutside(false);

        //  isNetworkConnectionAvailable();
        transparentStatusAndNavigation();


        cartDbHelper = new CartDbHelper(this);
        //   Integrate the DatabaseManager(SQLite) to get list of Product for search .

        databaseManager = new DatabaseManager(this).open();

        // To ge the list of products

        dealerCropList = databaseManager.getAllCategoryData();

        Log.e("HTTP", " Dealer Crops " + new Gson().toJson(dealerCropList));


        // Passing the userModel to ConfirmProduct Activty
        userInfo = (UserInfo) getIntent().getSerializableExtra("userInfo");

         // To Display the list of Search product in list
        mLayoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
        binding.listview.setLayoutManager(mLayoutManager);
        binding.listview.setHasFixedSize(true);
        binding.btnSearch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                // Write the text to search the product

                TextDidChange(binding.search.getText().toString());
                // GetProd(binding.search.getText().toString());
            }
        });

        binding.imgClose.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {


                binding.search.getText().clear();


            }
        });


        binding.imgback.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(AddProductActivity.this, ProductItemListActivity.class);
                intent.putExtra("userInfo", (Serializable) userInfo);
                startActivity(intent);
                finish();
            }
        });


//        binding.search.addTextChangedListener(new TextWatcher() {
//            @Override
//            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
//
//
//            }
//
//            @Override
//            public void onTextChanged(CharSequence s, int start, int before, int count) {
//
//            }
//
//            @Override
//            public void afterTextChanged(Editable s) {
//
//
//            }
//        });
//


    }

    // search form the DB and pass the tempary list

    public void TextDidChange(String text) {

        if (text.length() == 0) {

            tempProductList = new ArrayList<>(dealerCropList);
        } else {
            for (DealerCrop item : dealerCropList) {
                if ((!item.getCropName().isEmpty()) && item.getCropName().toLowerCase(Locale.ROOT).contains(text.toLowerCase(Locale.ROOT)))
                    tempProductList.add(item);
            }
        }
     //   set the adapter to set the search product to list
        setadapter(tempProductList);


    }

//    private vois applyFilterOnData( List<DealerCrop> oldList) {
//        List<DealerCrop> newList = new ArrayList<>();
//        Log.e(" List ", " List  " + new Gson().toJson(newList));
//
//        return newList;
//
//    }


    private void GetProd(String name) {

        dialog.show();
        Call<BaseApiModel<List<CartItem>>> modelCall = ApiHandler.getApiInterface().getProditem("Bearer " + sessionManager.getToken(), name);
//        Log.e("Tag", "response" + modelCall.toString());
        Log.e(" HTTP ", "Request " + modelCall.request().toString());

        modelCall.enqueue(new Callback<BaseApiModel<List<CartItem>>>() {
            @Override
            public void onResponse(Call<BaseApiModel<List<CartItem>>> baseApiModelCall, Response<BaseApiModel<List<CartItem>>> response) {

                Log.e(" HTTP ", " Response " + baseApiModelCall.request().toString());
                dialog.dismiss();
                try {
                    if (response.isSuccessful()) {
                        boolean status = response.body().getData().getSuccess();
                        if (status) {


                            //    List<ProductSearchItemList> = response.body().getData().getResponse();

                            List<CartItem> itemLists = response.body().getData().getData();

                            if (itemLists != null) {
                                searchItemLists = itemLists;

                                setadapter(tempProductList);


                            } else {
                                ShowMsg("No Data Found Server!");

                            }

                        }


                    } else {

                        if (response.code() == 401) {
                            String msg = "Your session is expired please login again!";
                            ShowMsg(msg);
                            Intent intent = new Intent(AddProductActivity.this, SignInActivity.class);
                            startActivity(intent);
                            dialog.dismiss();
                        } else if (response.code() == 500) {
                            String msg = "Internal server error!";
                            ShowMsg(msg);
                            dialog.dismiss();
                        } else {

                            ShowMsg(response.body().getData().getMessage());
                            dialog.dismiss();
                        }


                    }


                } catch (Exception e) {
                    e.printStackTrace();

                    Log.e("Tag", "error=" + e.toString());
                    Toast.makeText(AddProductActivity.this, "" + e.toString(), Toast.LENGTH_SHORT).show();
                    // dialog.dismiss();

                }
            }

            @Override
            public void onFailure(Call<BaseApiModel<List<CartItem>>> call, Throwable t) {
                dialog.dismiss();
                Log.e("Tag", "error" + t.toString());
                Toast.makeText(AddProductActivity.this, "" + t.toString(), Toast.LENGTH_SHORT).show();
            }
        });


    }

    private void setadapter(List<DealerCrop> tempProductList) {

        // firstly check the list size

        if (tempProductList.size() < 1) {
            binding.lyNotfound.setVisibility(View.VISIBLE);
            binding.listview.setVisibility(View.GONE);
            tempProductList.clear();

        } else {
            binding.lyNotfound.setVisibility(View.GONE);
            binding.listview.setVisibility(View.VISIBLE);
            // pass the list to adapter to set in layout
            ProductSeacrhItemAdapter adapter = new ProductSeacrhItemAdapter(this, tempProductList);
            binding.listview.setAdapter(adapter);
            adapter.notifyDataSetChanged();

            // when user click on items
            adapter.setOnItemClickListener(new ProductSeacrhItemAdapter.OnItemClickListener() {
                @Override
                public void onItemClick(View view, DealerCrop obj, int position) {

                    // add the selected value to cart list
//                List<CartItem> cartItems = Arrays.asList(obj);
                    cartDbHelper.addItemToCart(obj.getDealerCropVariety().get(position));
                    Intent intent = new Intent(AddProductActivity.this, ProductItemListActivity.class);
//                intent.putExtra("obj", (Serializable) obj);
                    intent.putExtra("userInfo", (Serializable) userInfo);
                    startActivity(intent);
                    SuccessMsg("Selected item successfully add in your cart",Toast.LENGTH_SHORT);

                }
            });


        }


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

    public void ShowMsg(String msg) {
        Toast.makeText(AddProductActivity.this, "" + msg, Toast.LENGTH_SHORT).show();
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