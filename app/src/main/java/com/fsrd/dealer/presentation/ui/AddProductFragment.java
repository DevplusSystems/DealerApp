package com.fsrd.dealer.presentation.ui;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.fsrd.dealer.Adapter.ProductSeacrhitem.ProductSeacrhItemAdapter;
import com.fsrd.dealer.Model.GetDash.DealerCrop;
import com.fsrd.dealer.Model.GetDash.DealerCropVariety;
import com.fsrd.dealer.Model.UserModel.UserInfo;
import com.fsrd.dealer.R;
import com.fsrd.dealer.Utility.ItemAnimation;
import com.fsrd.dealer.data.local.entity.DealerCropVarietyEntity;
import com.fsrd.dealer.databinding.ActivityAddProductBinding;
import com.fsrd.dealer.presentation.base.BaseFragment;
import com.fsrd.dealer.presentation.viewmodel.DashboardViewModel;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class AddProductFragment extends BaseFragment {

    private ActivityAddProductBinding binding;
    private NavController navController;
    private DashboardViewModel dashboardViewModel;
    private UserInfo userInfo;
    private List<DealerCrop> dealerCropList = new ArrayList<>();
    private List<DealerCrop> tempProductList = new ArrayList<>();
    private RecyclerView.LayoutManager mLayoutManager;
    private int animation_type = ItemAnimation.BOTTOM_UP;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        dashboardViewModel = new ViewModelProvider(this).get(DashboardViewModel.class);
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = ActivityAddProductBinding.inflate(inflater, container, false);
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
        dashboardViewModel.getLocalDealerCrops().observe(getViewLifecycleOwner(), dealerCrops -> {
            if (dealerCrops != null) {
                dealerCropList = convertToDealerCropList(dealerCrops);
                tempProductList = new ArrayList<>(dealerCropList);
            }
        });

        mLayoutManager = new LinearLayoutManager(requireContext(), LinearLayoutManager.VERTICAL, false);
        binding.listview.setLayoutManager(mLayoutManager);
        binding.listview.setHasFixedSize(true);
    }

    private void setupClickListeners() {
        binding.btnSearch.setOnClickListener(v -> {
            String searchText = binding.search.getText().toString();
            filterProducts(searchText);
        });

        binding.imgClose.setOnClickListener(v -> {
            binding.search.getText().clear();
            tempProductList = new ArrayList<>(dealerCropList);
            setAdapter(tempProductList);
        });

        binding.imgback.setOnClickListener(v -> {
            navController.navigateUp();
        });

        binding.search.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}

            @Override
            public void afterTextChanged(Editable s) {
                filterProducts(s.toString());
            }
        });
    }

    private void filterProducts(String text) {
        tempProductList.clear();
        
        if (text.isEmpty()) {
            tempProductList.addAll(dealerCropList);
        } else {
            for (DealerCrop item : dealerCropList) {
                if (item.getCropName() != null && 
                    item.getCropName().toLowerCase(Locale.ROOT).contains(text.toLowerCase(Locale.ROOT))) {
                    tempProductList.add(item);
                }
            }
        }
        
        setAdapter(tempProductList);
    }

    private void setAdapter(List<DealerCrop> productList) {
        if (productList.isEmpty()) {
            binding.lyNotfound.setVisibility(View.VISIBLE);
            binding.listview.setVisibility(View.GONE);
        } else {
            binding.lyNotfound.setVisibility(View.GONE);
            binding.listview.setVisibility(View.VISIBLE);
            
            ProductSeacrhItemAdapter adapter = new ProductSeacrhItemAdapter(requireContext(), productList);
            binding.listview.setAdapter(adapter);
            adapter.notifyDataSetChanged();
            
            adapter.setOnItemClickListener((view, obj, position) -> {
                // Add to cart logic here
                SuccessMsg("Selected item added to cart", android.widget.Toast.LENGTH_SHORT);
                
                Bundle bundle = new Bundle();
                bundle.putSerializable("userInfo", (Serializable) userInfo);
                navController.navigate(R.id.action_addProductFragment_to_productItemListFragment, bundle);
            });
        }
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
            for (DealerCropVarietyEntity entity : entities) {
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
}
