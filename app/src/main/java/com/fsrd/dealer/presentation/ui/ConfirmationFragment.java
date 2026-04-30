package com.fsrd.dealer.presentation.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import com.fsrd.dealer.R;
import com.fsrd.dealer.databinding.ActivityConfirmationScrBinding;
import com.fsrd.dealer.presentation.base.BaseFragment;

public class ConfirmationFragment extends BaseFragment {

    private ActivityConfirmationScrBinding binding;
    private NavController navController;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = ActivityConfirmationScrBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        
        navController = Navigation.findNavController(view);
        setupClickListeners();
    }

    private void setupClickListeners() {
        binding.btnHome.setOnClickListener(v -> {
            navController.navigate(R.id.action_confirmationFragment_to_orderDetailListFragment);
        });
    }
}
