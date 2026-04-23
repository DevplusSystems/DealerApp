package com.fsrd.dealer.presentation.ui;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.fsrd.dealer.Adapter.DealerCrop.CropGridAdapter;
import com.fsrd.dealer.Adapter.DealerCrop.CropSubGridAdapter;
import com.fsrd.dealer.Adapter.DealerCrop.DealerCropCatAdapter;
import com.fsrd.dealer.Model.GetDash.DealerCrop;
import com.fsrd.dealer.Model.GetDash.DealerCropVariety;
import com.fsrd.dealer.Model.GetDash.UserAddress;
import com.fsrd.dealer.Model.UIColors;
import com.fsrd.dealer.R;
import com.fsrd.dealer.Utility.ItemAnimation;
import com.fsrd.dealer.Utility.SessionManager;
import com.fsrd.dealer.databinding.ActivityMainBinding;
import com.fsrd.dealer.presentation.base.BaseFragment;
import com.fsrd.dealer.presentation.viewmodel.DashboardViewModel;
import com.fsrd.dealer.databinding.DialogLogoutBinding;
import com.fsrd.dealer.Services.SharedPrefApi;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class MainFragment extends BaseFragment {

    private ActivityMainBinding binding;
    private DashboardViewModel dashboardViewModel;
    private NavController navController;
    private SessionManager sessionManager;
    private SharedPrefApi sharedPrefApi;
    private UserAddress obj;
    private List<DealerCropVariety> dealerCropSubCategory = new ArrayList<>();
    private List<DealerCrop> dealerCropList = new ArrayList<>();
    private int animation_type = ItemAnimation.BOTTOM_UP;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = ActivityMainBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        
        navController = Navigation.findNavController(view);
        initializeData();
        setupClickListeners();
    }

    private void initializeData() {
        SharedPreferences mPrefs = requireActivity().getSharedPreferences("shared preferences", Context.MODE_PRIVATE);
        String json = mPrefs.getString("useraddr", "");
        obj = new com.google.gson.Gson().fromJson(json, UserAddress.class);

        if (obj != null) {
            setUserAddress(obj);
        }

        // Load dealer crops from local database (via ViewModel)
        dashboardViewModel = new androidx.lifecycle.ViewModelProvider(this).get(DashboardViewModel.class);
        dashboardViewModel.getLocalDealerCrops().observe(getViewLifecycleOwner(), dealerCrops -> {
            if (dealerCrops != null) {
                dealerCropList = convertToDealerCropList(dealerCrops);
                setDealerCrops(dealerCropList);
            }
        });

        RecyclerView.LayoutManager mLayoutManager = new LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false);
        binding.listview.setLayoutManager(mLayoutManager);
        binding.listview.setHasFixedSize(true);

        binding.imgLogout.setOnClickListener(v -> showLogoutDialog());

        binding.mysale.setOnClickListener(v -> {
            navController.navigate(R.id.action_mainFragment_to_mySaleFragment);
        });

        binding.sync.setOnClickListener(v -> {
            if (isNetworkConnectionAvailable()) {
                // Sync data from API
                String token = sessionManager.getToken();
                if (token != null) {
                    dashboardViewModel.fetchDashboardData(token);
                }
            } else {
                ErrorMsg("No internet connection", Toast.LENGTH_SHORT);
            }
        });

        binding.imgMap.setOnClickListener(v -> {
            Bundle bundle = new Bundle();
            bundle.putSerializable("addr", obj);
            navController.navigate(R.id.action_mainFragment_to_locationFragment, bundle);
        });

        binding.lyTotalabsent.setOnClickListener(v -> {
            // Navigate to order detail list
        });

        binding.txtCat.setOnClickListener(v -> {
            // Show all categories
        });
    }

    private List<DealerCrop> convertToDealerCropList(List<com.fsrd.dealer.data.local.entity.DealerCropEntity> entities) {
        List<DealerCrop> list = new ArrayList<>();
        for (com.fsrd.dealer.data.local.entity.DealerCropEntity entity : entities) {
            DealerCrop crop = new DealerCrop();
            crop.setId(entity.getId());
            crop.setCropId(entity.getCropId());
            crop.setCropName(entity.getCropName());
            crop.setImage(entity.getImage());
            crop.setTotalItems(entity.getTotalItems());
            crop.setDealerCropVariety(convertToDealerCropVarietyList(entity.getDealerCropVariety()));
            list.add(crop);
        }
        return list;
    }

    private List<DealerCropVariety> convertToDealerCropVarietyList(List<com.fsrd.dealer.data.local.entity.DealerCropVarietyEntity> entities) {
        List<DealerCropVariety> list = new ArrayList<>();
        if (entities != null) {
            for (com.fsrd.dealer.data.local.entity.DealerCropVarietyEntity entity : entities) {
                DealerCropVariety variety = new DealerCropVariety();
                variety.setId(entity.getId());
                variety.setVarietyId(entity.getVarietyId());
                variety.setVarietyName(entity.getVarietyName());
                variety.setImage(entity.getImage());
                variety.setTotalItems(entity.getTotalItems());
                list.add(variety);
            }
        }
        return list;
    }

    private void setUserAddress(UserAddress userAddress) {
        binding.txtName.setText(isEmptyOrValue(sessionManager.getUserName()));
        binding.txtDesg.setText(isEmptyOrValue(userAddress.getAddress()));
        binding.txtProdin.setText(isEmptyOrValue(sessionManager.getprodin().toString()));
        binding.txtProdout.setText(isEmptyOrValue(sessionManager.getprodout().toString()));
    }

    private void setDealerCrops(List<DealerCrop> dealerCropList) {
        DealerCropCatAdapter catAdapter = new DealerCropCatAdapter(requireContext(), dealerCropList);
        binding.listview.setAdapter(catAdapter);
        catAdapter.notifyDataSetChanged();

        stockAdapter(dealerCropList);

        catAdapter.setOnItemClickListener((view, obj, position) -> {
            setUnSelectedView(binding.txtCat, binding.catView);
            dealerCropSubCategory = new ArrayList<>(); // Load from database
            setSubCatData(dealerCropSubCategory);
        });
    }

    private void stockAdapter(List<DealerCrop> dealerCropList) {
        setSelectedView(binding.txtCat, binding.catView);

        CropSubGridAdapter adapter = new CropSubGridAdapter(requireContext(), dealerCropList, animation_type);
        binding.viewInstock.setAdapter(adapter);
        adapter.notifyDataSetChanged();
    }

    private void setSubCatData(List<DealerCropVariety> dealerCropSubCategory) {
        CropGridAdapter adapter = new CropGridAdapter(requireContext(), dealerCropSubCategory, animation_type);
        binding.viewInstock.setAdapter(adapter);
        adapter.notifyDataSetChanged();
    }

    private void showLogoutDialog() {
        DialogLogoutBinding logoutBinding = DialogLogoutBinding.inflate(getLayoutInflater());

        androidx.appcompat.app.AlertDialog dialog = new androidx.appcompat.app.AlertDialog.Builder(requireContext())
                .setView(logoutBinding.getRoot())
                .create();

        dialog.show();

        logoutBinding.btnYes.setOnClickListener(v -> {
            SharedPreferences settings = requireActivity().getSharedPreferences("shared", Context.MODE_PRIVATE);
            settings.edit().clear().apply();
            sessionManager.logoutUser();
            navController.navigate(R.id.action_mainFragment_to_signInFragment);
            dialog.dismiss();
        });

        logoutBinding.btnCancel.setOnClickListener(v -> {
            dialog.dismiss();
        });
    }

    private void setupClickListeners() {
        // Additional click listeners if needed
    }
}
