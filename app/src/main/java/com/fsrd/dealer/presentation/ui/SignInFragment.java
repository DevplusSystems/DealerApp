package com.fsrd.dealer.presentation.ui;

import android.content.Context;
import android.os.Bundle;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;

import com.fsrd.dealer.R;
import com.fsrd.dealer.data.model.Result;
import com.fsrd.dealer.databinding.ActivitySignInBinding;
import com.fsrd.dealer.presentation.base.BaseFragment;
import com.fsrd.dealer.presentation.viewmodel.SignInViewModel;
import com.fsrd.dealer.presentation.viewmodel.DashboardViewModel;
import com.fsrd.dealer.Services.SharedPrefApi;
import com.fsrd.dealer.Utility.SessionManager;

public class SignInFragment extends BaseFragment {

    private ActivitySignInBinding binding;
    private SignInViewModel signInViewModel;
    private DashboardViewModel dashboardViewModel;
    private NavController navController;

    private SessionManager sessionManager;
    private SharedPrefApi sharedPrefApi;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = ActivitySignInBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        
        navController = Navigation.findNavController(view);
        initializeViewModels();
        setupObservers();
        setupClickListeners();
    }

    private void initializeViewModels() {
        signInViewModel = new ViewModelProvider(this).get(SignInViewModel.class);
        dashboardViewModel = new ViewModelProvider(this).get(DashboardViewModel.class);
    }

    private void setupObservers() {
        signInViewModel.getIsLoading().observe(getViewLifecycleOwner(), isLoading -> {
            // Show/hide progress dialog
        });

        signInViewModel.getLoginResult().observe(getViewLifecycleOwner(), result -> {
            if (result.isSuccess()) {
                String accessToken = result.getData();
                if (accessToken != null) {
                    sessionManager.createLoginSession(requireContext(), accessToken);
                    sessionManager.saveToken(accessToken);
                    fetchDashboardData(accessToken);
                }
            } else {
                ErrorMsg(result.getError(), Toast.LENGTH_SHORT);
            }
        });

        dashboardViewModel.getIsLoading().observe(getViewLifecycleOwner(), isLoading -> {
            // Show/hide progress dialog
        });

        dashboardViewModel.getDashboardDataResult().observe(getViewLifecycleOwner(), result -> {
            if (result.isSuccess()) {
                com.fsrd.dealer.data.remote.model.GetDash.GetDashboardData dashboardData = result.getData();
                if (dashboardData != null) {
                    saveDashboardData(dashboardData);
                    fetchProvinces(sessionManager.getToken());
                }
            } else {
                ErrorMsg(result.getError(), Toast.LENGTH_SHORT);
            }
        });

        dashboardViewModel.getProvincesResult().observe(getViewLifecycleOwner(), result -> {
            if (result.isSuccess()) {
                java.util.List<com.fsrd.dealer.data.local.entity.ProvinceEntity> provinces = result.getData();
                if (provinces != null) {
                    sharedPrefApi.putList("prov", provinces);
                    navigateToMain();
                }
            } else {
                ErrorMsg(result.getError(), Toast.LENGTH_SHORT);
            }
        });
    }

    private void setupClickListeners() {
        binding.btn.setOnClickListener(v -> {
            String email = binding.etemail.getText().toString();
            String password = binding.etpassword.getText().toString();

            if (email.isEmpty()) {
                binding.etemail.setError("The item cannot be empty");
            } else if (password.isEmpty()) {
                binding.etpassword.setError("The item cannot be empty");
            } else {
                signInViewModel.login(email, password);
            }
        });
    }

    private void fetchDashboardData(String accessToken) {
        dashboardViewModel.fetchDashboardData(accessToken);
    }

    private void fetchProvinces(String accessToken) {
        dashboardViewModel.fetchProvinces(accessToken);
    }

    private void saveDashboardData(com.fsrd.dealer.data.remote.model.GetDash.GetDashboardData dashboardData) {
        sessionManager.saveUserName(dashboardData.getName());
        sessionManager.saveProdin(dashboardData.getProductIn());
        sessionManager.saveProdout(dashboardData.getProductOut());

        // Save user address to SharedPreferences
        requireActivity().getSharedPreferences("shared preferences", Context.MODE_PRIVATE)
                .edit()
                .putString("useraddr", new com.google.gson.Gson().toJson(dashboardData.getUserAddress()))
                .apply();
    }

    private void navigateToMain() {
        if (navController != null) {
            navController.navigate(R.id.action_signInFragment_to_mainFragment);
        }
    }

    public void ShowHidePass(View view) {
        if (view.getId() == R.id.show_pass_btn) {
            if (binding.etpassword.getTransformationMethod().equals(PasswordTransformationMethod.getInstance())) {
                ((ImageView) view).setImageResource(R.drawable.ic_visibility_off);
                binding.etpassword.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
            } else {
                ((ImageView) view).setImageResource(R.drawable.ic_visibility);
                binding.etpassword.setTransformationMethod(PasswordTransformationMethod.getInstance());
            }
        }
    }
}
