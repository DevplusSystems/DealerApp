package com.fsrd.dealer.presentation.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.fsrd.dealer.Adapter.Productout.ProductConfirmSaleListAdapter;
import com.fsrd.dealer.Adapter.Productout.ProductHistoryConfirmSaleAdapter;
import com.fsrd.dealer.Model.CartItem;
import com.fsrd.dealer.Model.SeedInventory.AddSaleRecord;
import com.fsrd.dealer.Model.SeedInventory.SaleDetails;
import com.fsrd.dealer.Model.UserModel.UserInfo;
import com.fsrd.dealer.Utility.ItemAnimation;
import com.fsrd.dealer.databinding.ActivityOrderSaleScreenBinding;
import com.fsrd.dealer.presentation.base.BaseFragment;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class OrderSaleScreenFragment extends BaseFragment {

    private ActivityOrderSaleScreenBinding binding;
    private NavController navController;
    private UserInfo userInfo = new UserInfo();
    private List<CartItem> cartItems = new ArrayList<>();
    private List<SaleDetails> saleDetails = new ArrayList<>();
    private AddSaleRecord addSaleRecord = new AddSaleRecord();
    private RecyclerView.LayoutManager mLayoutManager;
    private Integer type = 0;
    private String orderno = null;
    private int animation_type = ItemAnimation.BOTTOM_UP;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = ActivityOrderSaleScreenBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        
        navController = Navigation.findNavController(view);
        type = getArguments() != null ? getArguments().getInt("type", 0) : 0;
        orderno = getArguments() != null ? getArguments().getString("orderno") : null;
        addSaleRecord = (AddSaleRecord) getArguments() != null ? 
                (AddSaleRecord) getArguments().getSerializable("items") : null;
        userInfo = (UserInfo) getArguments() != null ? 
                (UserInfo) getArguments().getSerializable("userinfo") : null;

        initializeData();
        setupClickListeners();
    }

    private void initializeData() {
        if (type == 1) {
            binding.btnPro.setVisibility(View.GONE);
            binding.btnDelet.setVisibility(View.GONE);
        } else {
            binding.btnPro.setVisibility(View.VISIBLE);
            binding.btnDelet.setVisibility(View.VISIBLE);
        }

        mLayoutManager = new LinearLayoutManager(requireContext(), LinearLayoutManager.VERTICAL, false);
        binding.listview.setLayoutManager(mLayoutManager);
        binding.listview.setHasFixedSize(true);

        if (userInfo != null) {
            setUserInfo(userInfo);
        }

        if (addSaleRecord != null) {
            setAdapter(addSaleRecord.getSaleDetails());
        }
    }

    private void setupClickListeners() {
        binding.imgback.setOnClickListener(v -> navController.navigateUp());

        binding.btnPro.setOnClickListener(v -> {
            // Submit order to API
            SuccessMsg("Order submitted successfully", android.widget.Toast.LENGTH_SHORT);
            navController.navigate(R.id.action_orderSaleScreenFragment_to_confirmationFragment);
        });

        binding.btnDelet.setOnClickListener(v -> {
            // Delete order from local database
            navController.navigate(R.id.action_orderSaleScreenFragment_to_orderDetailListFragment);
        });
    }

    private void setUserInfo(UserInfo userInfo) {
        binding.txtName.setText(setEmptyOrValue(userInfo.getFarmerName()));
        binding.txtCnic.setText(setEmptyOrValue(userInfo.getCnic()));
        binding.txtPhone.setText(setEmptyOrValue(userInfo.getMobileNumber()));
        binding.txtCompydetails.setText(setEmptyOrValue(userInfo.getAddress()));

        if (userInfo.getOrderno() != null) {
            binding.txtTrackno.setText(userInfo.getOrderno());
        } else if (orderno != null) {
            binding.txtTrackno.setText(orderno);
        } else {
            binding.txtTrackno.setText(setEmptyOrValue(userInfo.getOrderno()));
        }
    }

    private void setAdapter(List<SaleDetails> recordList) {
        if (type == 1) {
            ProductHistoryConfirmSaleAdapter adapter = new ProductHistoryConfirmSaleAdapter(
                    requireContext(), recordList, animation_type);
            binding.listview.setAdapter(adapter);
        } else {
            ProductConfirmSaleListAdapter adapter = new ProductConfirmSaleListAdapter(
                    requireContext(), recordList, animation_type);
            binding.listview.setAdapter(adapter);
            adapter.setOnItemClickListener((view, saleDetails, position) -> {
                adapter.removeCartItem(saleDetails);
                adapter.notifyDataSetChanged();
            });
        }
    }

    public String setEmptyOrValue(String obj) {
        if (obj == null || obj.isEmpty()) {
            return "--";
        }
        return obj;
    }
}
