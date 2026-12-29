package com.example.albadiabetes;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;


import java.util.List;

@Dao
public interface GlucosaDao {

    @Insert
    void insertar(Glucosa glucosa);

    @Query("SELECT * FROM glucosa ORDER BY fecha ASC")
    List<Glucosa> obtenerTodos();

    @Query("DELETE FROM glucosa")
    void eliminarTodo();

}
