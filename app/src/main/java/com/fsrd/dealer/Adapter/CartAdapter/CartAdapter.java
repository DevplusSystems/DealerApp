package com.fsrd.dealer.Adapter.CartAdapter;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.fsrd.dealer.Helper.CartDbHelper;
import com.fsrd.dealer.Model.CartItem;
import com.fsrd.dealer.R;
import com.fsrd.dealer.Utility.ItemAnimation;

import java.util.List;

public class CartAdapter extends RecyclerView.Adapter<CartAdapter.CartViewHolder> {
    private List<CartItem> items;
    private CartDbHelper cartDbHelper;
    private int animation_type = 0;


    private CartAdapter.OnItemClickListener mOnItemClickListener;


    public interface OnItemClickListener {
        void onItemClick(View view, CartItem obj, int position);
    }

    public void setOnItemClickListener(final CartAdapter.OnItemClickListener mItemClickListener) {
        this.mOnItemClickListener = (CartAdapter.OnItemClickListener) mItemClickListener;
    }


//
//    public CartAdapter(List<CartItem> items, CartDbHelper cartDbHelper, int animation_type) {
//        this.animation_type = animation_type;
//        this.items = items;
//        this.cartDbHelper = cartDbHelper;
//    }


    public CartAdapter(List<CartItem> items, CartDbHelper cartDbHelper,int animation_type) {
        this.animation_type = animation_type;
        this.items = items;
        this.cartDbHelper = cartDbHelper;
    }

    @NonNull
    @Override
    public CartViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.cartitem_ly, parent, false);
        return new CartViewHolder(view);
    }
    public class CartViewHolder extends RecyclerView.ViewHolder {
        TextView itemName,Quantity,type,company,stock;
        ImageView incrementButton,decrementButton,removeButton;

        public CartViewHolder(@NonNull View itemView) {
            super(itemView);
            itemName = itemView.findViewById(R.id.txt_compy);
            type = itemView.findViewById(R.id.txt_type);
            company = itemView.findViewById(R.id.txt_compydetails);
            stock = itemView.findViewById(R.id.txt_stock);
            Quantity = itemView.findViewById(R.id.txt_qty);
            incrementButton = itemView.findViewById(R.id.increment_button);
            decrementButton = itemView.findViewById(R.id.decrement_button);
            removeButton = itemView.findViewById(R.id.txtstatus);
        }
    }

    public void removeCartItem(CartItem cartItem) {
        cartDbHelper.removeItemFromCart(cartItem.getItemName());
        items.remove(cartItem);
        notifyDataSetChanged();
    }



    @Override
    public void onBindViewHolder(@NonNull CartViewHolder holder, @SuppressLint("RecyclerView") int position) {
        CartViewHolder view=(CartViewHolder) holder;
        CartItem item = items.get(position);
        holder.itemName.setText(item.getCropname());
        holder.type.setText(item.getVarietyName());
        holder.company.setText(item.getCompany());
        holder.stock.setText(String.valueOf(item.getTotalItems()));
        holder.Quantity.setText(String.valueOf(item.getItemQuantity()));




        holder.incrementButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int quantity = item.getItemQuantity();
                if (quantity<item.getTotalItems())
                {
                    item.setItemQuantity(++quantity);
                    holder.Quantity.setText(String.valueOf(quantity));
                    cartDbHelper.updateItemQuantity(item.getId(), quantity);
                }

            }
        });
        holder.decrementButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int quantity = item.getItemQuantity();
                if (quantity > 0) {
                    item.setItemQuantity(--quantity);
                    holder.Quantity.setText(String.valueOf(quantity));
                    cartDbHelper.updateItemQuantity(item.getId(), quantity);
                    if (item.getItemQuantity() <= 0) {
                        removeCartItem(item);
                    }
                }


            }
        });


        holder.removeButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                int pos = holder.getAdapterPosition();
                // check if item still exists
                if (pos != RecyclerView.NO_POSITION) {
                    if (mOnItemClickListener != null) {

                        mOnItemClickListener.onItemClick(v, items.get(position), position);
                    }

                }

            }
        });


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