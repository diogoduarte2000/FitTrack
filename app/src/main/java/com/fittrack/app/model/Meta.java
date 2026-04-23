package com.fittrack.app.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "metas")
public class Meta {

    @PrimaryKey(autoGenerate = true)
    private int id;
    private int userId;
    private String tipo; // "Peso", "Calorias", "Treinos", "Hidratação"
    private float valorAtual;
    private float valorObjetivo;
    private Long dataAlvo; // nullable

    public Meta() {}

    public Meta(int userId, String tipo, float valorAtual, float valorObjetivo, Long dataAlvo) {
        this.userId = userId;
        this.tipo = tipo;
        this.valorAtual = valorAtual;
        this.valorObjetivo = valorObjetivo;
        this.dataAlvo = dataAlvo;
    }

    // Getters
    public int getId() { return id; }
    public int getUserId() { return userId; }
    public String getTipo() { return tipo; }
    public float getValorAtual() { return valorAtual; }
    public float getValorObjetivo() { return valorObjetivo; }
    public Long getDataAlvo() { return dataAlvo; }

    // Setters
    public void setId(int id) { this.id = id; }
    public void setUserId(int userId) { this.userId = userId; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public void setValorAtual(float valorAtual) { this.valorAtual = valorAtual; }
    public void setValorObjetivo(float valorObjetivo) { this.valorObjetivo = valorObjetivo; }
    public void setDataAlvo(Long dataAlvo) { this.dataAlvo = dataAlvo; }

    public float getProgresso() {
        if (valorObjetivo == 0) return 0;
        return Math.min((valorAtual / valorObjetivo) * 100, 100);
    }

    public boolean isAtingida() {
        return valorAtual >= valorObjetivo;
    }
}
