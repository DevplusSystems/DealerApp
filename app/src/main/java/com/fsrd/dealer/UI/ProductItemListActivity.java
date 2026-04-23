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

import com.fsrd.dealer.Adapter.CartAdapter.CartAdapter;
import com.fsrd.dealer.Helper.CartDbHelper;
import com.fsrd.dealer.Model.CartItem;
import com.fsrd.dealer.Model.UserModel.UserInfo;
import com.fsrd.dealer.R;
import com.fsrd.dealer.Utility.ItemAnimation;
import com.fsrd.dealer.databinding.ActivityProductItemListBinding;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class ProductItemListActivity extends AppCompatActivity {


    ActivityProductItemListBinding binding;
    CartDbHelper cartDbHelper;

    public UserInfo userInfo;

    List<CartItem> cartItems = new ArrayList<>();

    private RecyclerView.LayoutManager mLayoutManager;
    private int animation_type = ItemAnimation.BOTTOM_UP;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = binding.inflate(getLayoutInflater());
        View view = binding.getRoot();
        setContentView(view);
//        setContentView(R.layout.activity_product_item_list);


        mLayoutManager = new LinearLayoutManager(ProductItemListActivity.this, LinearLayoutManager.VERTICAL, false);
        binding.listview.setLayoutManager(mLayoutManager);
        binding.listview.setHasFixedSize(true);

        cartDbHelper = new CartDbHelper(this);
        userInfo = (UserInfo) getIntent().getSerializableExtra("userInfo");

            cartItems = cartDbHelper.getAllItemsInCart();

            if (cartItems.isEmpty())
            {
                binding.imgAddlist.setVisibility(View.VISIBLE);
                binding.listview.setVisibility(View.GONE);
            }
            else {

                binding.listview.setVisibility(View.VISIBLE);
                binding.imgAddlist.setVisibility(View.GONE);
                binding.btnPro.setVisibility(View.VISIBLE);

                CartAdapter adapter = new CartAdapter(cartItems, cartDbHelper,animation_type);
                binding.listview.setAdapter(adapter);
                adapter.setOnItemClickListener(new CartAdapter.OnItemClickListener() {
                    @Override
                    public void onItemClick(View view, CartItem cartItem, int position) {
                        adapter.removeCartItem(cartItem);
                        adapter.notifyDataSetChanged();
                        ErrorMsg("selected item remove from cart",Toast.LENGTH_SHORT);
                        if (cartItems.size()<1)
                        {
                            AlertMsg("Your cart list is empty now!",Toast.LENGTH_SHORT);
                            binding.imgAddlist.setVisibility(View.VISIBLE);
                            binding.listview.setVisibility(View.GONE);
                            binding.btnPro.setVisibility(View.GONE);
                        }
                    }
                });

                if (cartItems.size()<1)
                {
                    AlertMsg("Your cart list is empty now!",Toast.LENGTH_SHORT);
                    binding.imgAddlist.setVisibility(View.VISIBLE);
                    binding.listview.setVisibility(View.GONE);
                    binding.btnPro.setVisibility(View.GONE);
                }
            }


        // }

        // setAdapter(cartItem);
       // isNetworkConnectionAvailable();
        transparentStatusAndNavigation();


        binding.addProdlist.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {


                Intent intent = new Intent(ProductItemListActivity.this, AddProductActivity.class);
                intent.putExtra("userInfo", (Serializable) userInfo);
                startActivity(intent);


             //   finish();
            }
        });

        binding.btnPro.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {


                Intent intent = new Intent(ProductItemListActivity.this, ConfirmProductActivity.class);
                intent.putExtra("userInfo", (Serializable) userInfo);
                startActivity(intent);
//                finish();
            }
        });

        binding.imgback.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ProductItemListActivity.this, MySaleActivity.class);
                intent.putExtra("userInfo", (Serializable) userInfo);
                startActivity(intent);
            }
        });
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
    public void AlertMsg(String message, int duration) {
        LayoutInflater inflater = getLayoutInflater();
        View layout = inflater.inflate(R.layout.toast_alert, findViewById(R.id.custom_toast_container));

        ImageView imageView = layout.findViewById(R.id.imageView);
        imageView.setImageResource(R.drawable.ic_report);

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