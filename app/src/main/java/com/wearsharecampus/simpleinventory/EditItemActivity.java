package com.wearsharecampus.simpleinventory;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.wearsharecampus.simpleinventory.data.models.Item;
import com.wearsharecampus.simpleinventory.data.repositories.ItemRepository;
import com.wearsharecampus.simpleinventory.databinding.ActivityEditItemBinding;

public class EditItemActivity extends AppCompatActivity {
    private int editingItemId;
    private ActivityEditItemBinding binding;
    private ItemRepository itemRepository;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityEditItemBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        this.editingItemId = getIntent().getIntExtra("item_id", -1);

        this.itemRepository = new ItemRepository(this);

        if (editingItemId != -1) {
            itemRepository.getItemById(editingItemId).observe(this, item -> {
                if (item != null) {
                    binding.etItemName.setText(item.getName());
                    binding.etItemQuantity.setText(String.valueOf(item.getQuantity()));
                    binding.etItemPrice.setText(String.valueOf(item.getPrice()));
                    binding.actvItemCategory.setText(item.getCategory(), false);
                }
            });
        }

        binding.btnItemBack.setOnClickListener(v -> finish());
        binding.btnItemEdit.setOnClickListener(v -> handleItemEdit());
    }

    private void handleItemEdit() {
        // TODO: Handle item edit
        String name = binding.etItemName.getText().toString();
        String quantity = binding.etItemQuantity.getText().toString();
        String price = binding.etItemPrice.getText().toString();
        String category = binding.actvItemCategory.getText().toString();

        if (name.isEmpty() || quantity.isEmpty() || price.isEmpty() || category.isEmpty()) {
            Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            Item updatedItem = new Item(name, Integer.parseInt(quantity), Float.parseFloat(price), category);
            updatedItem.setId(editingItemId);

            itemRepository.updateItem(updatedItem);

            Toast.makeText(this, "Item updated", Toast.LENGTH_SHORT).show();
            finish();
        } catch (Exception e) {
            Toast.makeText(this, "Invalid input", Toast.LENGTH_SHORT).show();
        }
    }
}