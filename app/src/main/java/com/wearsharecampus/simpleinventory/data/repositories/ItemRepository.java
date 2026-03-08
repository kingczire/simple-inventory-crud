package com.wearsharecampus.simpleinventory.data.repositories;

import android.content.Context;

import androidx.lifecycle.LiveData;

import com.wearsharecampus.simpleinventory.data.AppDatabase;
import com.wearsharecampus.simpleinventory.data.dao.ItemDao;
import com.wearsharecampus.simpleinventory.data.models.Item;

import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class ItemRepository {
    private final ItemDao itemDao;
    private Executor executor = Executors.newSingleThreadExecutor();

    public ItemRepository(Context context) {
        AppDatabase database = AppDatabase.getInstance(context);
        itemDao = database.itemDao();
    }

    public LiveData<List<Item>> getAllItems() {
        return itemDao.getAllItems();
    }

    public LiveData<Item> getItemById(int id) {
        return itemDao.getItemById(id);
    }

    public void insertItem(Item item) {
        executor.execute(() -> itemDao.insertItem(item));
    }

    public void deleteItem(Item item) {
        executor.execute(() -> itemDao.deleteItem(item));
    }

    public void updateItem(Item item) {
        executor.execute(() -> itemDao.updateItem(item));
    }
}
