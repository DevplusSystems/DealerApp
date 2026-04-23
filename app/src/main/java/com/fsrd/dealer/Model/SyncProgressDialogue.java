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

public class SyncProgressDialogue extends Dialog {

    private ImageView gifImage;

    public SyncProgressDialogue(@NonNull Context context) {
        super(context);

        requestWindowFeature(Window.FEATURE_NO_TITLE);
        setCancelable(false);

        View view = LayoutInflater.from(context)
                .inflate(R.layout.sync_progress, null);
        setContentView(view);

        // ✅ Window safety + styling
        if (getWindow() != null) {
            Window window = getWindow();
            WindowManager.LayoutParams params = window.getAttributes();
            params.gravity = Gravity.CENTER;
            window.setAttributes(params);

            // Transparent background (modern look)
            window.setBackgroundDrawableResource(android.R.color.transparent);
        }

        gifImage = view.findViewById(R.id.gif);

        // ✅ Load GIF safely using Glide
        if (gifImage != null) {
            Glide.with(context.getApplicationContext())
                    .asGif()
                    .load(R.drawable.sync)
                    .into(gifImage);
        }
    }
}
