package com.benediktus.endemikdb.database;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import java.util.List;

@Dao
public interface EndemikDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertAll(List<EndemikEntity> data);

    @Query("SELECT * FROM endemik_table")
    List<EndemikEntity> getAllData();

    @Query("SELECT * FROM endemik_table WHERE tipe = 'Hewan'")
    List<EndemikEntity> getHewan();

    @Query("SELECT * FROM endemik_table WHERE tipe = 'Tumbuhan'")
    List<EndemikEntity> getTumbuhan();

    @Query("SELECT * FROM endemik_table WHERE nama LIKE '%' || :keyword || '%'")
    List<EndemikEntity> searchData(String keyword);

    @Query("SELECT * FROM endemik_table WHERE asal LIKE '%' || :wilayah || '%'")
    List<EndemikEntity> filterWilayah(String wilayah);

    @Query("SELECT * FROM endemik_table WHERE tipe = :tipe AND asal LIKE '%' || :wilayah || '%'")
    List<EndemikEntity> filterByTypeAndWilayah(
            String tipe,
            String wilayah
    );
}