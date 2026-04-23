package com.fsrd.dealer.Adapter.ProductSeacrhitem;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.fsrd.dealer.Model.GetDash.DealerCrop;
import com.fsrd.dealer.R;

import java.util.List;

public class ProductSeacrhItemAdapter extends RecyclerView.Adapter<ProductSeacrhItemAdapter.MyViewHolder> {
    Context context;

    private final List<DealerCrop> dealerCropList;

    private OnItemClickListener mOnItemClickListener;


    public interface OnItemClickListener {
        void onItemClick(View view, DealerCrop obj, int position);
    }

    public void setOnItemClickListener(final OnItemClickListener mItemClickListener) {
        this.mOnItemClickListener = mItemClickListener;
    }


    public ProductSeacrhItemAdapter(Context context, List<DealerCrop> dealerCropList) {
        this.context = context;
        this.dealerCropList = dealerCropList;
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder {
        //        // each data item is just a string in this case
        TextView crop,type,stock,compy;
        LinearLayout ly_searchdata;

        public MyViewHolder(View v) {
            super(v);
            compy = v.findViewById(R.id.txt_compy);
            type = v.findViewById(R.id.txt_type);
            crop = v.findViewById(R.id.txt_crop);
            stock = v.findViewById(R.id.txt_stock);
            ly_searchdata = v.findViewById(R.id.ly_searchdata);
        }
    }


    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.ly_searchprod, parent, false);

        return new MyViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull final MyViewHolder holder, @SuppressLint("RecyclerView") int position) {

        DealerCrop item = dealerCropList.get(position);

        String comp=item.getDealerCropVariety().get(position).getCompany();
        if (comp==null)
        {
            holder.compy.setText("--");
        }
        else if(comp.isEmpty()){
            holder.compy.setText("--");
        }
        else if (comp=="")
        {
            holder.compy.setText("---");

        }
        else {
            holder.compy.setText(setEmptyOrValue(item.getDealerCropVariety().get(position).getCompany()));

        }

        holder.compy.setText(setEmptyOrValue(item.getDealerCropVariety().get(position).getCompany()));
        holder.type.setText(setEmptyOrValue(item.getDealerCropVariety().get(position).getVarietyName()));
        holder.crop.setText(setEmptyOrValue(item.getCropName()));
        holder.stock.setText(setEmptyOrValue(item.getTotalItems().toString()));
        holder.ly_searchdata.setOnClickListener(v -> {
            int pos = holder.getAdapterPosition();
            // check if item still exists
            if (pos != RecyclerView.NO_POSITION) {
                if (mOnItemClickListener != null) {

                    mOnItemClickListener.onItemClick(v, dealerCropList.get(position), position);
                }

            }
        });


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