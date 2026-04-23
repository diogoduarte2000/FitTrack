package com.fittrack.app.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "calorias_registos")
public class CaloriasRegisto {

    @PrimaryKey(autoGenerate = true)
    private int id;
    private int userId;
    private String nome;
    private int calorias;
    private String tipo; // "Pequeno-almoço", "Almoço", "Jantar", "Snacks"
    private long data;

    public CaloriasRegisto() {}

    public CaloriasRegisto(int userId, String nome, int calorias, String tipo, long data) {
        this.userId = userId;
        this.nome = nome;
        this.calorias = calorias;
        this.tipo = tipo;
        this.data = data;
    }

    // Getters
    public int getId() { return id; }
    public int getUserId() { return userId; }
    public String getNome() { return nome; }
    public int getCalorias() { return calorias; }
    public String getTipo() { return tipo; }
    public long getData() { return data; }

    // Setters
    public void setId(int id) { this.id = id; }
    public void setUserId(int userId) { this.userId = userId; }
    public void setNome(String nome) { this.nome = nome; }
    public void setCalorias(int calorias) { this.calorias = calorias; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public void setData(long data) { this.data = data; }
}
