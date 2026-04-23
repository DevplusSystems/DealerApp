package com.fsrd.dealer.presentation.base;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.fsrd.dealer.Model.UIColors;
import com.fsrd.dealer.R;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public abstract class BaseActivity extends AppCompatActivity {

    private static final String TAG = "BaseActivity";

    @Override
    protected void onResume() {
        super.onResume();
        // Check network connection when activity resumes
        isNetworkConnectionAvailable();
    }

    public boolean isNetworkConnectionAvailable() {
        ConnectivityManager cm = (ConnectivityManager) getSystemService(Context.CONNECTIVITY_SERVICE);
        if (cm == null) return false;
        
        NetworkInfo activeNetwork = cm.getActiveNetworkInfo();
        boolean isConnected = activeNetwork != null && activeNetwork.isConnected();
        
        if (isConnected) {
            Log.d(TAG, "Network Connected");
            return true;
        } else {
            Log.d(TAG, "Network Not Connected");
            checkNetworkConnection();
            return false;
        }
    }

    public void checkNetworkConnection() {
        new AlertDialog.Builder(this)
                .setTitle("No internet Connection")
                .setMessage("Please turn on internet connection to continue")
                .setIcon(android.R.drawable.ic_dialog_alert)
                .setNegativeButton("close", (dialog, which) -> {
                    dialog.dismiss();
                    finish();
                })
                .show();
    }

    public void SuccessMsg(String message, int duration) {
        LayoutInflater inflater = getLayoutInflater();
        View layout = inflater.inflate(R.layout.toast_true, findViewById(R.id.custom_toast_container));

        ImageView imageView = layout.findViewById(R.id.imageView);
        imageView.setImageResource(R.drawable.ic_check);

        TextView textView = layout.findViewById(R.id.textView);
        textView.setText(message);

        Toast toast = new Toast(getApplicationContext());
        toast.setDuration(duration);
        toast.setView(layout);
        toast.show();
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

    public String isEmptyOrValue(String obj) {
        if (obj == null || obj.isEmpty()) {
            return "--";
        }
        return obj;
    }

    protected void setSelectedView(@NonNull TextView sender, @NonNull View view) {
        view.setBackgroundColor(UIColors.ColorApp);
        sender.setTextColor(UIColors.ColorApp);
    }

    protected void setUnSelectedView(@NonNull TextView sender, @NonNull View view) {
        view.setBackgroundColor(getResources().getColor(R.color.textcolor));
        sender.setTextColor(getResources().getColor(R.color.textcolor));
    }
}
