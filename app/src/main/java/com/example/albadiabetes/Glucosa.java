package com.example.albadiabetes;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity
public class Glucosa {

    @PrimaryKey(autoGenerate = true)
    public int id;

    public int nivel;
    public String fecha;
    public String momento;
}