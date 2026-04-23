package com.fittrack.app.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "treino_registos")
public class TreinoRegisto {

    @PrimaryKey(autoGenerate = true)
    private int id;
    private int userId;
    private String tipo; // "Cardio", "Musculação", "Flexibilidade"
    private String nome;
    private int duracao; // minutes
    private int calorias; // estimated burned
    private Integer series; // nullable — strength only
    private Integer reps; // nullable — strength only
    private Float pesoUsado; // nullable — strength only (kg)
    private Float distancia; // nullable — cardio only (km)
    private long data;

    public TreinoRegisto() {}

    public TreinoRegisto(int userId, String tipo, String nome, int duracao, int calorias, long data) {
        this.userId = userId;
        this.tipo = tipo;
        this.nome = nome;
        this.duracao = duracao;
        this.calorias = calorias;
        this.data = data;
    }

    // Getters
    public int getId() { return id; }
    public int getUserId() { return userId; }
    public String getTipo() { return tipo; }
    public String getNome() { return nome; }
    public int getDuracao() { return duracao; }
    public int getCalorias() { return calorias; }
    public Integer getSeries() { return series; }
    public Integer getReps() { return reps; }
    public Float getPesoUsado() { return pesoUsado; }
    public Float getDistancia() { return distancia; }
    public long getData() { return data; }

    // Setters
    public void setId(int id) { this.id = id; }
    public void setUserId(int userId) { this.userId = userId; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public void setNome(String nome) { this.nome = nome; }
    public void setDuracao(int duracao) { this.duracao = duracao; }
    public void setCalorias(int calorias) { this.calorias = calorias; }
    public void setSeries(Integer series) { this.series = series; }
    public void setReps(Integer reps) { this.reps = reps; }
    public void setPesoUsado(Float pesoUsado) { this.pesoUsado = pesoUsado; }
    public void setDistancia(Float distancia) { this.distancia = distancia; }
    public void setData(long data) { this.data = data; }
}
