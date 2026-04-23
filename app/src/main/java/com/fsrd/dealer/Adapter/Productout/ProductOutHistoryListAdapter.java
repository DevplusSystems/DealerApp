package com.fsrd.dealer.Adapter.Productout;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.fsrd.dealer.Helper.CartDbHelper;
import com.fsrd.dealer.Helper.DatabaseManager;
import com.fsrd.dealer.Model.SeedInventory.AddSaleRecord;
import com.fsrd.dealer.R;
import com.fsrd.dealer.Utility.ItemAnimation;

import java.util.List;

public class ProductOutHistoryListAdapter extends RecyclerView.Adapter<ProductOutHistoryListAdapter.CartViewHolder> {
    private List<AddSaleRecord> items;
    private CartDbHelper cartDbHelper;

   private DatabaseManager databaseManager ;

    private int animation_type = 0;

    private ProductOutHistoryListAdapter.OnItemClickListener mOnItemClickListener;


    public interface OnItemClickListener {
        void onItemClick(View view, AddSaleRecord obj, int position);
    }

    public void setOnItemClickListener(final ProductOutHistoryListAdapter.OnItemClickListener mItemClickListener) {
        this.mOnItemClickListener = mItemClickListener;
    }



    public ProductOutHistoryListAdapter(List<AddSaleRecord> items, int animation_type) {
        this.items = items;
        this.animation_type = animation_type;
    }



    @NonNull
    @Override
    public CartViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        RecyclerView.ViewHolder vh;
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.prodout_ly, parent, false);
        return new CartViewHolder(view);
    }
    public class CartViewHolder extends RecyclerView.ViewHolder {
        TextView username,phoneno,cnic,details,orderno,time;
        LinearLayout viewdetails;
        CheckBox checkBox;


        public CartViewHolder(@NonNull View itemView) {
            super(itemView);
            username = itemView.findViewById(R.id.txt_name);
            phoneno = itemView.findViewById(R.id.txt_phone);
            cnic = itemView.findViewById(R.id.txt_cnic);
            details = itemView.findViewById(R.id.txt_compydetails);
            orderno = itemView.findViewById(R.id.txt_trackno);
            time = itemView.findViewById(R.id.txt_date);
            viewdetails=itemView.findViewById(R.id.ly_viewdetails);
//            checkBox=itemView.findViewById(R.id.);

        }
    }



    @Override
    public void onBindViewHolder(@NonNull CartViewHolder holder, @SuppressLint("RecyclerView") int position) {

        CartViewHolder view=(CartViewHolder) holder;

        AddSaleRecord item = items.get(position);
        holder.username.setText(setEmptyOrValue(item.getUserInfos().getFarmerName()));
        holder.phoneno.setText(setEmptyOrValue(item.getUserInfos().getMobileNumber()));
        holder.cnic.setText(setEmptyOrValue(item.getUserInfos().getCnic()));
        holder.details.setText(setEmptyOrValue(item.getUserInfos().getAddress()));
        holder.orderno.setText(setEmptyOrValue(item.getOrderNumber()));


     //   holder.time.setText(setEmptyOrValue(String.valueOf(item.getCreated())));

        holder.viewdetails.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int pos = holder.getAdapterPosition();
                // check if item still exists
                if (pos != RecyclerView.NO_POSITION) {
                    if (mOnItemClickListener != null)
                    {
                        mOnItemClickListener.onItemClick(v, items.get(position), position);
                        // showCustomDialog();
                    }

                }
            }
        });

        setAnimation(view.itemView, position);

//
//        // holder.checkBox.setTag(R.integer.btnplusview, convertView);
//        holder.checkBox.setTag(position);
//        holder.checkBox.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                Integer pos = (Integer) holder.checkBox.getTag();
//
//                if (items.get(pos).getSelected()) {
//                    imageModelArrayList.get(pos).setSelected(false);
//                } else {
//                    imageModelArrayList.get(pos).setSelected(true);
//                }
//            }
//        });

    }

    @Override
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
                on_attach = false;
                super.onScrollStateChanged(recyclerView, newState);
            }
        });
        super.onAttachedToRecyclerView(recyclerView);
    }

    @Override
    public int getItemCount() {
        return items.size();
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