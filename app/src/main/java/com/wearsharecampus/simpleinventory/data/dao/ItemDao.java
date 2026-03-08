package com.wearsharecampus.simpleinventory.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.wearsharecampus.simpleinventory.data.models.Item;

import java.util.List;

@Dao
public interface ItemDao {
    @Query("SELECT * FROM items")
    LiveData<List<Item>> getAllItems();

    @Query("SELECT * FROM items WHERE id = :id")
    LiveData<Item> getItemById(int id);

    @Insert
    void insertItem(Item item);

    @Delete
    void deleteItem(Item item);

    @Update
    void updateItem(Item item);
}
