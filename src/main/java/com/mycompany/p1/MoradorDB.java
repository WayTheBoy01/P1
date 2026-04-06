/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.p1;


import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

/**
 *
 * @author hellena
 */
public class MoradorDB {
    
    
    public void salvar(Morador morador) 
    {
        String sql = "INSERT INTO moradores (nome,bi, apartamento, bloco, telefone, email) VALUES (?,?, ?, ?, ?,?)";
        
        try (Connection conn = new ConexaoDB().conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) 
        {
            
            stmt.setString(1, morador.getNome());
            stmt.setString(2, morador.getBi());
            stmt.setString(3, morador.getApartamento());
            stmt.setString(4, morador.getBloco());
            stmt.setString(5, morador.getTelefone());
            stmt.setString(6, morador.getEmail());
            
            stmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "Morador cadastrado com sucesso!");
            
        } 
        catch (SQLException e) 
        {
            JOptionPane.showMessageDialog(null, "Erro ao salvar: " + e.getMessage());
        }
    }

    public List<Morador> listarTodos() 
    {
        String sql = "SELECT * FROM moradores ORDER BY nome ASC";
        List<Morador> lista = new ArrayList<>();

        try (Connection conn = new ConexaoDB().conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery())
        {

            while (rs.next()) 
            {
                Morador m = new Morador();
                m.setId(rs.getInt("id"));
                m.setNome(rs.getString("nome"));
                m.setBi(rs.getString("bi"));
                m.setApartamento(rs.getString("apartamento"));
                m.setBloco(rs.getString("bloco"));
                m.setTelefone(rs.getString("telefone"));
                m.setEmail(rs.getString("email"));
                lista.add(m);
            }
        } 
        catch (SQLException e) 
        {
            System.err.println("Erro ao listar: " + e.getMessage());
        }
        return lista;
    }
    
     public void apagar(int id) 
            { 
           String sql = "DELETE FROM moradores WHERE id = ?";
    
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
}
