/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.p1;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

/**
 *
 * @author hellena
 */
public class Usuario {
    private int id;
    private String login;
    private String senha;
    private String Perfil;
    private static String usuarioLogado;
    private static String perfilLogado;
        
    public static void setSessao(String nome, String cargo) {
        usuarioLogado = nome;
        perfilLogado = cargo;
    }
    
    
    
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
    
    public boolean cadastrarUsuario(String login, String senha, String email, String perfil) {
    String sql = "INSERT INTO usuarios (login, senha , email, perfil) VALUES (?, ?, ?,?)";

    try (Connection conn2 = new ConexaoDB().conectar();
         PreparedStatement stmt = conn2.prepareStatement(sql)) {

        stmt.setString(1, login);
        stmt.setString(2, senha);
        stmt.setString(3, email);
        stmt.setString(4, perfil);
        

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

        public List<Usuario> listarUsuario() 
    {
        String sql = "SELECT * FROM usuarios ORDER BY id ASC";
        List<Usuario> lista = new ArrayList<>();

        try (Connection conn = new ConexaoDB().conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery())
        {

            while (rs.next()) 
            {
                Usuario u = new Usuario();
               u.setId(rs.getInt("id"));
               u.setLogin(rs.getString("login"));
               u.setPerfil(rs.getString("perfil"));
               u.setSenha(rs.getString("senha"));
                lista.add(u);
            }
        } 
        catch (SQLException e) 
        {
            System.err.println("Erro ao listar: " + e.getMessage());
        }
        return lista;
    }
        
        // MÉTODO PARA EDITAR
        public void editar(Usuario u) 
        {
         String sql = "UPDATE usuarios SET login = ?, senha = ?, perfil = ? WHERE id = ?";
    
             try (Connection conn = new ConexaoDB().conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
        
        stmt.setString(1, u.getLogin());
        stmt.setString(2, u.getSenha());
        stmt.setString(3, u.getPerfil());
        stmt.setInt(4, u.getId()); 
        
        stmt.execute();
        JOptionPane.showMessageDialog(null, "Usuário atualizado!");
    } 
             catch (SQLException e) 
    {
        JOptionPane.showMessageDialog(null, "Erro ao editar: " + e.getMessage());
    }
}

            // MÉTODO PARA APAGAR
            public void apagar(int id) 
            {
            String sql = "DELETE FROM usuarios WHERE id = ?";
    
     try (Connection conn = new ConexaoDB().conectar();
         PreparedStatement stmt = conn.prepareStatement(sql)) 
     {
        
        stmt.setInt(1, id);
        stmt.execute();
        JOptionPane.showMessageDialog(null, "Usuário excluído com sucesso!");
    } 
     catch (SQLException e) 
     {
        JOptionPane.showMessageDialog(null, "Erro ao excluir: " + e.getMessage());
    }
           }     
            
            
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public String getPerfil() {
        return Perfil;
    }

    public void setPerfil(String Perfil) {
        this.Perfil = Perfil;
    }

    public static String getUsuarioLogado() {
        return usuarioLogado;
    }

    public static void setUsuarioLogado(String usuarioLogado) {
        Usuario.usuarioLogado = usuarioLogado;
    }

    public static String getPerfilLogado() {
        return perfilLogado;
    }

    public static void setPerfilLogado(String perfilLogado) {
        Usuario.perfilLogado = perfilLogado;
    }
    
    
            
        
    
}
