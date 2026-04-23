package com.fsrd.dealer.presentation.ui;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.fsrd.dealer.R;
import com.fsrd.dealer.databinding.ActivityMainHostBinding;
import com.fsrd.dealer.Utility.SessionManager;
import com.fsrd.dealer.presentation.base.BaseActivity;

public class MainActivityNew extends BaseActivity {

    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_host);
    }
}
