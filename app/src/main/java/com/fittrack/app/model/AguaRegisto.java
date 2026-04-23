package com.fittrack.app.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "agua_registos")
public class AguaRegisto {

    @PrimaryKey(autoGenerate = true)
    private int id;
    private int userId;
    private int copos;
    private long data; // Normalized to midnight (start of day)

    public AguaRegisto() {}

    public AguaRegisto(int userId, int copos, long data) {
        this.userId = userId;
        this.copos = copos;
        this.data = data;
    }

    // Getters
    public int getId() { return id; }
    public int getUserId() { return userId; }
    public int getCopos() { return copos; }
    public long getData() { return data; }

    // Setters
    public void setId(int id) { this.id = id; }
    public void setUserId(int userId) { this.userId = userId; }
    public void setCopos(int copos) { this.copos = copos; }
    public void setData(long data) { this.data = data; }
}
