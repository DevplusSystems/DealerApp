package com.fsrd.dealer.Adapter.CartAdapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.fsrd.dealer.Helper.CartDbHelper;
import com.fsrd.dealer.Helper.DatabaseManager;
import com.fsrd.dealer.Model.CartItem;
import com.fsrd.dealer.Model.GetDash.DealerCrop;
import com.fsrd.dealer.Model.SeedInventory.SaleDetails;
import com.fsrd.dealer.R;
import com.fsrd.dealer.Utility.ItemAnimation;

import java.util.ArrayList;
import java.util.List;

public class CartItemListAdapter extends RecyclerView.Adapter<CartItemListAdapter.CartViewHolder> {
    private List<CartItem> items;
    private List<DealerCrop> dealerCropList=new ArrayList<>();
    private CartDbHelper cartDbHelper;
    Context context;

    private int animation_type = 0;



    private DatabaseManager databaseManager ;

    private CartItemListAdapter.OnItemClickListener mOnItemClickListener;


    public interface OnItemClickListener {
        void onItemClick(View view, SaleDetails obj, int position);
    }

    public void setOnItemClickListener(final CartItemListAdapter.OnItemClickListener mItemClickListener) {
        this.mOnItemClickListener = (CartItemListAdapter.OnItemClickListener) mItemClickListener;
    }





    public CartItemListAdapter(Context context, List<CartItem> items, int animation_type)
    {
        this.animation_type = animation_type;
        this.context = context;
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

        CartViewHolder view=(CartViewHolder) holder;

        CartItem item = items.get(position);
        holder.itemName.setText(item.getCropname());
        holder.type.setText(item.getVarietyName());
        holder.company.setText(item.getCompany());
        holder.Quantity.setText(String.valueOf(item.getItemQuantity()));

        databaseManager = new DatabaseManager(context.getApplicationContext()).open();
        dealerCropList=databaseManager.getAllCategoryData();

        for (DealerCrop dealercrop:dealerCropList)
        {

            if (dealercrop.getCropId()==item.getCrop())
            {
                Integer removeitems = item.getItemQuantity();
                Integer itemquantity =dealerCropList.get(position).getTotalItems()-removeitems;
                databaseManager.updateCateData(dealerCropList.get(position).getCropId(), itemquantity);
                databaseManager.updateSubCateData(dealerCropList.get(position).getCropId(), itemquantity);

            }

        }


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


}