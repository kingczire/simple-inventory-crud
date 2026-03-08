package com.wearsharecampus.simpleinventory;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.wearsharecampus.simpleinventory.data.models.Item;
import com.wearsharecampus.simpleinventory.data.repositories.ItemRepository;
import com.wearsharecampus.simpleinventory.databinding.ActivityMainBinding;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;
    private ItemAdapter itemAdapter;
    private List<Item> items;
    private ItemRepository itemRepository;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        this.itemRepository = new ItemRepository(this);

        this.items = new ArrayList<>();

        this.itemAdapter = new ItemAdapter(items);

        binding.rvItemList.setLayoutManager(new LinearLayoutManager(this));
        binding.rvItemList.setAdapter(itemAdapter);

        binding.btnFabAdd.setOnClickListener(v -> {
            Intent intent = new Intent(this, AddItemActivity.class);
            startActivity(intent);
        });

        itemRepository.getAllItems().observe(this, itemsFromDb -> {
            if (itemsFromDb != null) {
                this.items = itemsFromDb;

                itemAdapter.setItems(items);
                itemAdapter.notifyDataSetChanged();

                if (items.isEmpty()) {
                    Toast.makeText(this, "No items found", Toast.LENGTH_SHORT).show();
                }
            }
        });

        itemAdapter.setOnItemClickListener(new ItemAdapter.OnItemClickListener() {
            @Override
            public void onEditClick(int position) {
                // Check if the list actually has data at this position to prevent crashes
                if (position < items.size()) {
                    Item item = items.get(position);

                    // FIX 3: Ensure EditItemActivity actually exists in your project!
                    Intent intent = new Intent(MainActivity.this, EditItemActivity.class);
                    intent.putExtra("item_id", item.getId());
                    startActivity(intent);
                }
            }

            @Override
            public void onDeleteClick(int position) {
                // TODO: Handle delete
                Item item = items.get(position);
                itemRepository.deleteItem(item);

                Toast.makeText(MainActivity.this, "Item deleted", Toast.LENGTH_SHORT).show();
            }
        });
    }
}