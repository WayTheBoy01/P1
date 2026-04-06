/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.p1;


public class Morador {
    private int id;
    private String nome;
    private String bi;
    private String bloco;
    private String apartamento;
    private String telefone;
    private String email;

    // Construtor Vazio
    public Morador() {}

    // Construtor Completo
    public Morador(String nome, String apartamento, String bloco, String telefone) {
        this.nome = nome;
        this.apartamento = apartamento;
        this.bloco = bloco;
        this.telefone = telefone;
    }
        
    
    // Getters e Setters
    public int getId() 
    {
        return id; 
    }
    public void setId(int id) 
    {
        this.id = id; 
    }

    public String getNome()
    {
        return nome; 
    }
    public void setNome(String nome) { 
        
        this.nome = nome;
    
    }

    public String getApartamento() 
    {
        return apartamento; 
    }
    public void setApartamento(String apartamento)
    {
        this.apartamento = apartamento; 
    }

    public String getBloco()
    {
        return bloco; 
    }
    public void setBloco(String bloco)
    {
        this.bloco = bloco;
    }

    public String getTelefone() 
    { 
        return telefone; 
    }
    public void setTelefone(String telefone)
    { 
        this.telefone = telefone;
    }
    
     public String getBi()
    {
        return bi; 
    }
    public void setBi(String bi)
    {
        this.bi = bi;
    }
    
     public String getEmail()
    {
        return email; 
    }
    public void setEmail(String email)
    {
        this.email = email;
    }
    
}
