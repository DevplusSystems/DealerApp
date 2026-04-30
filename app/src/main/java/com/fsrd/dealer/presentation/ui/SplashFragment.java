package com.fsrd.dealer.presentation.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;

import com.fsrd.dealer.R;
import com.fsrd.dealer.Utility.SessionManager;
import com.fsrd.dealer.Services.SharedPrefApi;
import com.fsrd.dealer.databinding.ActivitySplashBinding;
import com.fsrd.dealer.presentation.base.BaseFragment;

public class SplashFragment extends BaseFragment {

    private ActivitySplashBinding binding;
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
        binding = ActivitySplashBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        
        navController = Navigation.findNavController(view);
        startAnimation();
    }

    private void startAnimation() {
        Animation a = new AlphaAnimation(0.00f, 1.00f);
        a.setDuration(2000);
        a.setAnimationListener(new Animation.AnimationListener() {
            public void onAnimationStart(Animation animation) {
                binding.spImg.setVisibility(View.VISIBLE);
            }

            public void onAnimationRepeat(Animation animation) {
            }

            public void onAnimationEnd(Animation animation) {
                navigateToNextScreen();
            }
        });

        binding.spImg.startAnimation(a);
    }

    private void navigateToNextScreen() {
        new android.os.Handler().postDelayed(() -> {
            if (sessionManager != null && sessionManager.checkLogin()){
                navController.navigate(R.id.action_splashFragment_to_mainFragment);
            } else {
                navController.navigate(R.id.action_splashFragment_to_signInFragment);
            }
        }, 0);
    }
}
