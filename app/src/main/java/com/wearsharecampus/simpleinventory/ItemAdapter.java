package com.wearsharecampus.simpleinventory;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.wearsharecampus.simpleinventory.data.models.Item;
import com.wearsharecampus.simpleinventory.databinding.LayoutItemBinding;

import java.util.List;

public class ItemAdapter extends RecyclerView.Adapter<ItemAdapter.ItemViewHolder> {
    private List<Item> items;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onEditClick(int position);
        void onDeleteClick(int position);
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
    }

    public void setItems(List<Item> items) {
        this.items = items;
        notifyDataSetChanged();
    }

    public ItemAdapter(List<Item> items) {
        this.items = items;
    }

    @NonNull
    @Override
    public ItemViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutItemBinding binding = LayoutItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new ItemViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ItemViewHolder holder, int position) {
        holder.binding.tvItemTitle.setText(items.get(position).getName());
        holder.binding.tvItemPrice.setText(String.valueOf(items.get(position).getPrice()));
        holder.binding.tvCategory.setText(items.get(position).getCategory());
        holder.binding.tvItemStock.setText("Stock: " + items.get(position).getQuantity());
        holder.binding.tvItemPrice.setText(String.valueOf(items.get(position).getPrice()));

        holder.binding.btnItemDelete.setOnClickListener(v -> {
            if (listener != null) listener.onDeleteClick(position);
        });
        holder.binding.btnItemEdit.setOnClickListener(v -> {
            if (listener != null) listener.onEditClick(position);
        });
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    public static class ItemViewHolder extends RecyclerView.ViewHolder {
        private final LayoutItemBinding binding;

        public ItemViewHolder(LayoutItemBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
