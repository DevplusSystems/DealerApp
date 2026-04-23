package com.fsrd.dealer.Adapter.Productout;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.fsrd.dealer.Helper.CartDbHelper;
import com.fsrd.dealer.Helper.DatabaseManager;
import com.fsrd.dealer.Model.SeedInventory.SaleDetails;
import com.fsrd.dealer.R;
import com.fsrd.dealer.Utility.ItemAnimation;

import java.util.List;

public class ProductHistoryConfirmSaleAdapter extends RecyclerView.Adapter<ProductHistoryConfirmSaleAdapter.CartViewHolder> {
    private List<SaleDetails> items;
    private CartDbHelper cartDbHelper;
    Context context;
    private int animation_type = 0;

   private DatabaseManager databaseManager ;

    private ProductHistoryConfirmSaleAdapter.OnItemClickListener mOnItemClickListener;


    public interface OnItemClickListener {
        void onItemClick(View view, SaleDetails obj, int position);
    }

    public void setOnItemClickListener(final ProductHistoryConfirmSaleAdapter.OnItemClickListener mItemClickListener) {
        this.mOnItemClickListener = mItemClickListener;
    }

//
//    public void removeCartItem(SaleDetails saleDetails)
//    {
//        databaseManager = new DatabaseManager(context.getApplicationContext()).open();
//        databaseManager.removeItemFromlist(saleDetails.getLotnumber());
//        items.remove(saleDetails);
//        notifyDataSetChanged();
//    }



    public ProductHistoryConfirmSaleAdapter(Context context, List<SaleDetails> items, int animation_type) {
        this.context = context;
        this.items = items;
        this.animation_type = animation_type;

    }



    @NonNull
    @Override
    public CartViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.confirmitem_ly, parent, false);
        return new CartViewHolder(view);
    }
    public class CartViewHolder extends RecyclerView.ViewHolder {
        TextView itemName,Quantity,type,company;
        ImageView removeButton;


        public CartViewHolder(@NonNull View itemView) {
            super(itemView);
            itemName = itemView.findViewById(R.id.txt_compy);
            type = itemView.findViewById(R.id.txt_type);
            company = itemView.findViewById(R.id.txt_compydetails);
            Quantity = itemView.findViewById(R.id.txt_qty);
          //  removeButton = itemView.findViewById(R.id.txtstatus);
        }
    }



    @Override
    public void onBindViewHolder(@NonNull CartViewHolder holder, @SuppressLint("RecyclerView") int position) {
        CartViewHolder view=(CartViewHolder) holder;
        SaleDetails item = items.get(position);
        holder.itemName.setText(item.getCropname());
        holder.type.setText(item.getVarietyName());
        holder.company.setText(item.getCompany());
        holder.Quantity.setText(String.valueOf(item.getNumberOfBagsSold()));


//        holder.removeButton.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v)
//            {
//                int pos = holder.getAdapterPosition();
//                // check if item still exists
//                if (pos != RecyclerView.NO_POSITION) {
//                    if (mOnItemClickListener != null) {
//
//                        mOnItemClickListener.onItemClick(v, items.get(position), position);
//                    }
//
//                }
//
//            }
//        });
        setAnimation(view.itemView, position);

    }


    private int lastPosition = -1;
    private boolean on_attach = true;

    private void setAnimation(View view, int position) {
        if (position > lastPosition) {
            ItemAnimation.animate(view, on_attach ? position : -1, animation_type);
            lastPosition = position;
        }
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

    public String setEmptyOrValue(String obj) {
        if (obj == null || obj.isEmpty()) {
            return "--";
        }
//        String[] sp = obj.split("\\.");
//        return sp[0];
        return obj;
    }
}