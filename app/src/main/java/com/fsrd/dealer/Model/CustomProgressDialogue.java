package com.fsrd.dealer.Model;

import android.app.Dialog;
import android.content.Context;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;

import androidx.annotation.NonNull;

import com.bumptech.glide.Glide;
import com.fsrd.dealer.R;

public class CustomProgressDialogue extends Dialog {

    private ImageView gifImage;

    public CustomProgressDialogue(@NonNull Context context) {
        super(context);

        requestWindowFeature(Window.FEATURE_NO_TITLE);
        setCancelable(false);

        View view = LayoutInflater.from(context)
                .inflate(R.layout.custom_progress, null);
        setContentView(view);

        // Safe null check for window
        if (getWindow() != null) {
            WindowManager.LayoutParams params = getWindow().getAttributes();
            params.gravity = Gravity.CENTER;
            getWindow().setAttributes(params);

            // Optional: transparent background
            getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        }

        // ✅ If using GIF via Glide
        gifImage = view.findViewById(R.id.gif);

        // Load GIF (optional)
        if (gifImage != null) {
            Glide.with(context)
                    .asGif()
                    .load(R.drawable.custom)
                    .into(gifImage);
        }
    }
}
