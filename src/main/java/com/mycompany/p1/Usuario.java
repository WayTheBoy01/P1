/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.p1;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author hellena
 */
public class Usuario {
    private int id;
    private String login;
    private String senha;
    private static String usuarioLogado;
    public boolean autenticarUsuario(String login, String senha) {
        
        String sql = "SELECT * FROM usuarios WHERE login = ? AND senha = ?";
        
       
        try (Connection conn = new ConexaoDB().conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, login);
            stmt.setString(2, senha);
            
            ResultSet rs = stmt.executeQuery();
            return rs.next(); // Retorna true se encontrar o usuário
            
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean cadastrarUsuario(String login, String senha, String email) {
    String sql = "INSERT INTO usuarios (login, senha , email) VALUES (?, ?, ?)";

    try (Connection conn2 = new ConexaoDB().conectar();
         PreparedStatement stmt = conn2.prepareStatement(sql)) {

        stmt.setString(1, login);
        stmt.setString(2, senha);
        stmt.setString(3, email);

        stmt.execute(); // Executa a inserção no banco
        return true;    // Se chegou aqui, deu certo
        
    } catch (SQLException e) 
    {
        // O código 1062 é o erro padrão do MySQL para 'Entrada Duplicada'
    if (e.getErrorCode() == 1062) 
    {
        System.out.println("Erro: Este login já existe no banco.");
    } else {
        System.out.println("Erro de SQL: " + e.getMessage());
    }
    return false;
    }
    
    
}

    public static void setUsuarioLogado(String nome) {
        usuarioLogado = nome;
    }

    // Método para recuperar quem está logado (Get)
    public static String getUsuarioLogado() {
        return usuarioLogado;
    }
    
    
}
