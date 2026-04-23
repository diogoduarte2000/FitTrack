package com.fittrack.app.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "peso_registos")
public class PesoRegisto {

    @PrimaryKey(autoGenerate = true)
    private int id;
    private int userId;
    private float peso;
    private long data;
    private float imc;

    public PesoRegisto() {}

    public PesoRegisto(int userId, float peso, long data, float imc) {
        this.userId = userId;
        this.peso = peso;
        this.data = data;
        this.imc = imc;
    }

    // Getters
    public int getId() { return id; }
    public int getUserId() { return userId; }
    public float getPeso() { return peso; }
    public long getData() { return data; }
    public float getImc() { return imc; }

    // Setters
    public void setId(int id) { this.id = id; }
    public void setUserId(int userId) { this.userId = userId; }
    public void setPeso(float peso) { this.peso = peso; }
    public void setData(long data) { this.data = data; }
    public void setImc(float imc) { this.imc = imc; }
}
