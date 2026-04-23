package com.fsrd.dealer.Adapter.DealerCrop;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.fsrd.dealer.Model.GetDash.DealerCropVariety;
import com.fsrd.dealer.R;
import com.fsrd.dealer.Utility.ItemAnimation;

import java.util.List;

public class CropGridAdapter extends ArrayAdapter<DealerCropVariety>
{

    Context context;
    private List<DealerCropVariety> dealerCropList;

    private int animation_type = 0;

    public CropGridAdapter(@NonNull Context context, List<DealerCropVariety> courseModelArrayList, int animation_type) {
        super(context, 0,animation_type,courseModelArrayList);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {

        View listitemView = convertView;
        if (listitemView == null) {
            // Layout Inflater inflates each item to be displayed in GridView.
            listitemView = LayoutInflater.from(getContext()).inflate(R.layout.ly_itemstock, parent, false);
        }

        DealerCropVariety dealerCropVariety = getItem(position);
        TextView cropname = listitemView.findViewById(R.id.cropname);
        TextView totalitem = listitemView.findViewById(R.id.totalitem);
        ImageView catimage = listitemView.findViewById(R.id.card_view_image);

        cropname.setText(setEmptyOrValue(dealerCropVariety.getCropName()));
        totalitem.setText(setEmptyOrValue(dealerCropVariety.getTotalItems().toString()));
//        catimage.setImageResource(dealerCropVariety.getImage());
//        Glide.with(context)
//                .load("url here") // image url
//                .placeholder(R.drawable.icon_weat) // any placeholder to load at start
//                .error(R.drawable.icon_weat)  // any image in case of error
//                .override(200, 200) // resizing
//                .centerCrop()
//                .into(catimage);



        setAnimation(listitemView,position);

        return listitemView;
    }

    private int lastPosition = -1;
    private boolean on_attach = true;

    private void setAnimation(View view, int position) {
        if (position > lastPosition) {
            ItemAnimation.animate(view, on_attach ? position : -1, animation_type);
            lastPosition = position;
        }
    }

    public String setEmptyOrValue(String obj) {
        if (obj == null || obj.isEmpty()) {
            return "--";
        }
//        String[] sp = obj.split("\\.");
//        return sp[0];
        return obj;
    }
}