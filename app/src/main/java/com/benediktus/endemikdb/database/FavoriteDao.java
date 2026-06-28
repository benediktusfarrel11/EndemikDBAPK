package com.benediktus.endemikdb.database;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import java.util.List;

@Dao
public interface FavoriteDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertFavorite(FavoriteEntity data);

    @Query("SELECT * FROM favorite_table")
    List<FavoriteEntity> getAllFavorite();

    @Query("DELETE FROM favorite_table WHERE id = :id")
    void deleteFavorite(String id);

    @Query("SELECT COUNT(*) FROM favorite_table WHERE id = :id")
    int checkFavorite(String id);
}