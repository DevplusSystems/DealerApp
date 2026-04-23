package com.fsrd.dealer.Adapter.DealerCrop;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.fsrd.dealer.Model.GetDash.DealerCropVariety;
import com.fsrd.dealer.R;

import java.util.List;

public class DealerCropSubCatAdapter extends RecyclerView.Adapter<DealerCropSubCatAdapter.MyViewHolder> {
    Context context;
    int count = 0;
    private List<DealerCropVariety> dealerCropList;

    private DealerCropSubCatAdapter.OnItemClickListener mOnItemClickListener;
    private static int lastClickedPosition=-1;


    public interface OnItemClickListener {
        void onItemClick(View view, DealerCropVariety obj, int position);
    }

    public void setOnItemClickListener(final DealerCropSubCatAdapter.OnItemClickListener mItemClickListener) {
        this.mOnItemClickListener = (DealerCropSubCatAdapter.OnItemClickListener) mItemClickListener;
    }


    public DealerCropSubCatAdapter(Context context, List<DealerCropVariety> dealerCropList) {
        this.context = context;
        this.dealerCropList = dealerCropList;
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder {
        //        // each data item is just a string in this case
        TextView name,totalitem;
        View catview;
        ImageView catimage;
        LinearLayout catitem_ly;

        public MyViewHolder(View v) {
            super(v);
            name = v.findViewById(R.id.cropname);
            totalitem = v.findViewById(R.id.totalitem);
            catimage=v.findViewById(R.id.card_view_image);

        }
    }


    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.ly_itemstock, parent, false);

        MyViewHolder vh = new MyViewHolder(v);

        return vh;
    }

    @Override
    public void onBindViewHolder(@NonNull final MyViewHolder holder, @SuppressLint("RecyclerView") int position) {

        DealerCropVariety item = dealerCropList.get(position);

        holder.name.setText(setEmptyOrValue(item.getVarietyName()));
        holder.totalitem.setText(setEmptyOrValue(item.getTotalItems().toString()));


        Glide.with(context)
                .load("url here") // image url
                .placeholder(R.drawable.icon_weat) // any placeholder to load at start
                .error(R.drawable.icon_weat)  // any image in case of error
                .override(200, 200) // resizing
                .centerCrop()
                .into(holder.catimage);

//        holder.catitem_ly.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                int pos = holder.getAdapterPosition();
//                // check if item still exists
//                if (pos != RecyclerView.NO_POSITION) {
//                    if (mOnItemClickListener != null)
//                    {
//
//                        mOnItemClickListener.onItemClick(v, dealerCropList.get(position), position);
//                        holder.catview.setBackgroundColor(UIColors.ColorApp);
//                        holder.name.setTextColor(UIColors.ColorApp);
//                        if (lastClickedPosition != -1)
//                            notifyItemChanged(lastClickedPosition);
//                        lastClickedPosition = position;
//
//
//                        // showCustomDialog();
//                    } else {
//                        holder.catview.setBackgroundColor(UIColors.DefultColor);
//                        holder.name.setTextColor(UIColors.DefultColor);
//                    }
//
//                }
//            }
//        });


    }

    @Override
    public long getItemId(int i) {
        return 0;
    }

    @Override
    public int getItemCount() {
        return dealerCropList.size();
        // return leavesList.size();
    }


    @Override
    public int getItemViewType(int i) {
        return 0;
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