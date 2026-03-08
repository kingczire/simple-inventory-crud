package com.wearsharecampus.simpleinventory;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.wearsharecampus.simpleinventory.data.models.Item;
import com.wearsharecampus.simpleinventory.data.repositories.ItemRepository;
import com.wearsharecampus.simpleinventory.databinding.ActivityAddItemBinding;

public class AddItemActivity extends AppCompatActivity {
    private ActivityAddItemBinding binding;
    private ItemRepository itemRepository;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityAddItemBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        this.itemRepository = new ItemRepository(this);


        String[] categories = getResources().getStringArray(R.array.inventory_categories);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_dropdown_item_1line, categories);

        binding.actvItemCategory.setAdapter(adapter);
        binding.btnItemBack.setOnClickListener(v -> finish());
        binding.btnItemAdd.setOnClickListener(v -> handleItemAdd());
    }

    private void handleItemAdd() {
        // TODO: Handle item add logic here
        String name = binding.etItemName.getText().toString();
        String quantity = binding.etItemQuantity.getText().toString();
        String priceStr = binding.etItemPrice.getText().toString();
        String category = binding.actvItemCategory.getText().toString();

        if (name.isEmpty() || quantity.isEmpty() || priceStr.isEmpty() || category.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            int qty = Integer.parseInt(quantity);
            float price = Float.parseFloat(priceStr);

            Item newItem = new Item(name, qty, price, category);
            itemRepository.insertItem(newItem);

            Toast.makeText(this, "Item added successfully", Toast.LENGTH_SHORT).show();
            finish();
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers", Toast.LENGTH_SHORT).show();
        }
    }
}