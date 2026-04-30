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

import com.fsrd.dealer.Adapter.Productout.ProductOutHistoryListAdapter;
import com.fsrd.dealer.Adapter.Productout.ProductOutListAdapter;
import com.fsrd.dealer.Model.SeedInventory.AddSaleRecord;
import com.fsrd.dealer.Model.UIColors;
import com.fsrd.dealer.R;
import com.fsrd.dealer.Utility.ItemAnimation;
import com.fsrd.dealer.databinding.ActivityOderDetailListBinding;
import com.fsrd.dealer.presentation.base.BaseFragment;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class OrderDetailListFragment extends BaseFragment {

    private ActivityOderDetailListBinding binding;
    private NavController navController;
    private List<AddSaleRecord> recordList = new ArrayList<>();
    private RecyclerView.LayoutManager mLayoutManager;
    private Integer start = 0, limit = 10;
    private Integer type = 0;
    private String sort = "", order = "";
    private Boolean status = false;
    private int animation_type = ItemAnimation.LEFT_RIGHT;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = ActivityOderDetailListBinding.inflate(inflater, container, false);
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
        mLayoutManager = new LinearLayoutManager(requireContext(), LinearLayoutManager.VERTICAL, false);
        binding.listview.setLayoutManager(mLayoutManager);
        binding.listview.setHasFixedSize(true);

        // Load orders from local database (via ViewModel)
        // For now, using placeholder logic
        if (recordList.size() >= 1) {
            binding.sync.setVisibility(View.GONE);
            binding.lyNotfound.setVisibility(View.GONE);
            binding.listview.setVisibility(View.VISIBLE);
            binding.lyPage.setVisibility(View.VISIBLE);
            setAdapter(recordList);
        } else {
            binding.lyNotfound.setVisibility(View.VISIBLE);
            binding.listview.setVisibility(View.GONE);
        }
    }

    private void setupClickListeners() {
        binding.imgback.setOnClickListener(v -> navController.navigateUp());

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
            // Fetch history from API
        });

        binding.sync.setOnClickListener(v -> {
            if (status) {
                start = 0;
                limit = 10;
                sort = "";
                order = "";
                type = 1;
                // Fetch history from API
            }
        });

        binding.lyNext.setOnClickListener(v -> {
            if (type == 1) {
                start = start + 10;
                limit = 10;
                sort = "";
                order = "";
                type = 1;
                // Fetch history from API
            }
        });

        binding.lyPrev.setOnClickListener(v -> {
            if (type == 1) {
                start = start - 10;
                limit = 10;
                sort = "";
                order = "";
                type = 1;
                // Fetch history from API
            }
        });
    }

    private void setAdapter(List<AddSaleRecord> recordList) {
        if (type == 0) {
            binding.lyPage.setVisibility(View.GONE);

            ProductOutListAdapter adapter = new ProductOutListAdapter(recordList, animation_type);
            binding.listview.setAdapter(adapter);

            adapter.setOnItemClickListener((view, obj, position) -> {
                Bundle bundle = new Bundle();
                bundle.putSerializable("items", (Serializable) obj);
                bundle.putString("orderno", obj.getOrderNumber());
                bundle.putSerializable("userinfo", (Serializable) obj.getUserInfos());
                bundle.putInt("type", type);
                navController.navigate(R.id.action_orderDetailListFragment_to_orderSaleScreenFragment, bundle);
            });
        } else {
            if (recordList.size() > 0) {
                binding.lyPage.setVisibility(View.VISIBLE);

                if (start > 1) {
                    binding.lyNext.setVisibility(View.VISIBLE);
                }
                if (start < 10) {
                    binding.lyPrev.setVisibility(View.GONE);
                } else {
                    binding.lyPrev.setVisibility(View.VISIBLE);
                }

                Integer tPage = start + limit;
                Integer cPage = start;
                binding.txtTpage.setText(cPage.toString() + "/" + tPage.toString());

                ProductOutHistoryListAdapter adapter = new ProductOutHistoryListAdapter(recordList, animation_type);
                binding.listview.setAdapter(adapter);

                adapter.setOnItemClickListener((view, obj, position) -> {
                    Bundle bundle = new Bundle();
                    bundle.putSerializable("items", (Serializable) obj);
                    bundle.putString("orderno", obj.getOrderNumber());
                    bundle.putSerializable("userinfo", (Serializable) obj.getUserInfos());
                    bundle.putInt("type", type);
                    navController.navigate(R.id.action_orderDetailListFragment_to_orderSaleScreenFragment, bundle);
                });
            } else {
                binding.lyPage.setVisibility(View.VISIBLE);
                if (start < 10) {
                    binding.lyPrev.setVisibility(View.GONE);
                } else {
                    binding.lyPrev.setVisibility(View.VISIBLE);
                }

                Integer tPage = start + limit;
                Integer cPage = start;
                binding.txtTpage.setText(cPage.toString() + "/" + tPage.toString());

                binding.lyNotfound.setVisibility(View.VISIBLE);
                binding.listview.setVisibility(View.GONE);
                binding.lyNext.setVisibility(View.GONE);
            }
        }
    }

    private void setSelectedView(android.widget.TextView sender) {
        sender.setTextColor(UIColors.blackColor);
    }

    private void setUnSelectedView(android.widget.TextView sender) {
        sender.setTextColor(getResources().getColor(R.color.textcolor));
    }
}
