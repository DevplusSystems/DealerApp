package com.fsrd.dealer.presentation.base;

import android.content.Context;
import android.content.DialogInterface;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;

import com.fsrd.dealer.Model.UIColors;
import com.fsrd.dealer.R;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public abstract class BaseFragment extends Fragment {

    private static final String TAG = "BaseFragment";

    public boolean isNetworkConnectionAvailable() {
        Context context = requireContext();
        ConnectivityManager cm = (ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE);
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
        new AlertDialog.Builder(requireContext())
                .setTitle("No internet Connection")
                .setMessage("Please turn on internet connection to continue")
                .setIcon(android.R.drawable.ic_dialog_alert)
                .setNegativeButton("close", (dialog, which) -> {
                    dialog.dismiss();
                    requireActivity().finish();
                })
                .show();
    }

    public void SuccessMsg(String message, int duration) {
        LayoutInflater inflater = LayoutInflater.from(requireContext());
        View layout = inflater.inflate(R.layout.toast_true, requireActivity().findViewById(R.id.custom_toast_container));

        ImageView imageView = layout.findViewById(R.id.imageView);
        imageView.setImageResource(R.drawable.ic_check);

        TextView textView = layout.findViewById(R.id.textView);
        textView.setText(message);

        Toast toast = new Toast(requireContext());
        toast.setDuration(duration);
        toast.setView(layout);
        toast.show();
    }

    public void ErrorMsg(String message, int duration) {
        LayoutInflater inflater = LayoutInflater.from(requireContext());
        View layout = inflater.inflate(R.layout.toast_error, requireActivity().findViewById(R.id.custom_toast_container));

        ImageView imageView = layout.findViewById(R.id.imageView);
        imageView.setImageResource(R.drawable.ic_error);

        TextView textView = layout.findViewById(R.id.textView);
        textView.setText(message);

        Toast toast = new Toast(requireContext());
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
