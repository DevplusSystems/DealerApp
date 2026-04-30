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

import com.fsrd.dealer.Adapter.CartAdapter.CartItemListAdapter;
import com.fsrd.dealer.Model.CartItem;
import com.fsrd.dealer.Model.SeedInventory.SaleDetails;
import com.fsrd.dealer.Model.UserModel.UserInfo;
import com.fsrd.dealer.R;
import com.fsrd.dealer.Utility.ItemAnimation;
import com.fsrd.dealer.databinding.ActivityConfirmProductBinding;
import com.fsrd.dealer.presentation.base.BaseFragment;

import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class ConfirmProductFragment extends BaseFragment {

    private ActivityConfirmProductBinding binding;
    private NavController navController;
    private UserInfo userInfo;
    private List<CartItem> cartItems = new ArrayList<>();
    private List<SaleDetails> saleDetails = new ArrayList<>();
    private int animation_type = ItemAnimation.BOTTOM_UP;
    private RecyclerView.LayoutManager mLayoutManager;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = ActivityConfirmProductBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        
        navController = Navigation.findNavController(view);
        userInfo = getArguments() != null ? (UserInfo) getArguments().getSerializable("userInfo") : null;

        initializeData();
        setupClickListeners();
    }

    private void initializeData() {
        // Load cart items from local database (via ViewModel or Repository)
        // For now, using placeholder logic
        mLayoutManager = new LinearLayoutManager(requireContext(), LinearLayoutManager.VERTICAL, false);
        binding.listview.setLayoutManager(mLayoutManager);
        binding.listview.setHasFixedSize(true);

        setCartItemList();
        setPersonalInfo();

        binding.txtDate.setText(new SimpleDateFormat("dd-MM-yyyy", Locale.getDefault()).format(new Date()));
    }

    private void setupClickListeners() {
        binding.imgback.setOnClickListener(v -> navController.navigateUp());

        binding.btnEdit.setOnClickListener(v -> {
            Bundle bundle = new Bundle();
            bundle.putSerializable("userInfo", (Serializable) userInfo);
            navController.navigate(R.id.action_confirmProductFragment_to_mySaleFragment, bundle);
        });

        binding.btnPro.setOnClickListener(v -> {
            // Save order to database
            // Clear cart
            SuccessMsg("Your order successfully added!", android.widget.Toast.LENGTH_SHORT);
            navController.navigate(R.id.action_confirmProductFragment_to_mainFragment);
        });
    }

    private void setCartItemList() {
        CartItemListAdapter adapter = new CartItemListAdapter(requireContext(), cartItems, animation_type);
        binding.listview.setAdapter(adapter);
    }

    private void setPersonalInfo() {
        if (userInfo != null) {
            binding.txtName.setText(isEmptyOrValue(userInfo.getFarmerName()));
            binding.txtPhone.setText(isEmptyOrValue(userInfo.getMobileNumber()));
            binding.txtCnic.setText(isEmptyOrValue(userInfo.getCnic()));
            binding.txtHome.setText(isEmptyOrValue(userInfo.getAddress()));
        }
    }
}
