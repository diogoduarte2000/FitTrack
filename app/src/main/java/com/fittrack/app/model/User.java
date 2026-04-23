package com.fittrack.app.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "users")
public class User {

    @PrimaryKey(autoGenerate = true)
    private int id;
    private String nome;
    private int idade;
    private String genero;
    private float altura;
    private String nivelAtividade;
    private String objetivo;
    private int objetivoCaloricodiario;
    private int objetivoAguaDiario;
    private int objetivoTreinosSemanal;

    public User() {
        this.objetivoCaloricodiario = 2000;
        this.objetivoAguaDiario = 8;
        this.objetivoTreinosSemanal = 3;
    }

    // Getters
    public int getId() { return id; }
    public String getNome() { return nome; }
    public int getIdade() { return idade; }
    public String getGenero() { return genero; }
    public float getAltura() { return altura; }
    public String getNivelAtividade() { return nivelAtividade; }
    public String getObjetivo() { return objetivo; }
    public int getObjetivoCaloricodiario() { return objetivoCaloricodiario; }
    public int getObjetivoAguaDiario() { return objetivoAguaDiario; }
    public int getObjetivoTreinosSemanal() { return objetivoTreinosSemanal; }

    // Setters
    public void setId(int id) { this.id = id; }
    public void setNome(String nome) { this.nome = nome; }
    public void setIdade(int idade) { this.idade = idade; }
    public void setGenero(String genero) { this.genero = genero; }
    public void setAltura(float altura) { this.altura = altura; }
    public void setNivelAtividade(String nivelAtividade) { this.nivelAtividade = nivelAtividade; }
    public void setObjetivo(String objetivo) { this.objetivo = objetivo; }
    public void setObjetivoCaloricodiario(int objetivoCaloricodiario) { this.objetivoCaloricodiario = objetivoCaloricodiario; }
    public void setObjetivoAguaDiario(int objetivoAguaDiario) { this.objetivoAguaDiario = objetivoAguaDiario; }
    public void setObjetivoTreinosSemanal(int objetivoTreinosSemanal) { this.objetivoTreinosSemanal = objetivoTreinosSemanal; }
}
