package com.fsrd.dealer.Adapter.Productout;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.fsrd.dealer.Helper.CartDbHelper;
import com.fsrd.dealer.Helper.DatabaseManager;
import com.fsrd.dealer.Model.SeedInventory.SaleDetails;
import com.fsrd.dealer.R;

import java.util.List;

public class ProductSaleListAdapter extends RecyclerView.Adapter<ProductSaleListAdapter.CartViewHolder> {
    private List<SaleDetails> items;
    private CartDbHelper cartDbHelper;

   private DatabaseManager databaseManager ;

    private ProductSaleListAdapter.OnItemClickListener mOnItemClickListener;


    public interface OnItemClickListener {
        void onItemClick(View view, SaleDetails obj, int position);
    }

    public void setOnItemClickListener(final ProductSaleListAdapter.OnItemClickListener mItemClickListener) {
        this.mOnItemClickListener = mItemClickListener;
    }



    public ProductSaleListAdapter(List<SaleDetails> items) {
        this.items = items;
    }



    @NonNull
    @Override
    public CartViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.confirmitem_ly, parent, false);
        return new CartViewHolder(view);
    }
    public class CartViewHolder extends RecyclerView.ViewHolder {
        TextView itemName,Quantity,type,company;


        public CartViewHolder(@NonNull View itemView) {
            super(itemView);
            itemName = itemView.findViewById(R.id.txt_compy);
            type = itemView.findViewById(R.id.txt_type);
            company = itemView.findViewById(R.id.txt_compydetails);
            Quantity = itemView.findViewById(R.id.txt_qty);

        }
    }



    @Override
    public void onBindViewHolder(@NonNull CartViewHolder holder, @SuppressLint("RecyclerView") int position) {
        SaleDetails item = items.get(position);
        holder.itemName.setText(item.getCropname());
        holder.type.setText(item.getVarietyName());
        holder.company.setText(item.getVarietyName());
        holder.Quantity.setText(String.valueOf(item.getNumberOfBagsSold()));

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