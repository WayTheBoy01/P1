/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.p1;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 *
 * @author hellena
 */
public class Aluno {
    public void cadastrarCompleto(String nome, String curso, String telefone, String data, String descricao, String sexo, String matricula) throws SQLException {
    String sql = "INSERT INTO alunos (nome, curso, telefone, data_nascimento, descricao, sexo, matricula) VALUES (?, ?, ?, ?, ?, ?, ?)";
    
    try (Connection conn = new ConexaoDB().conectar();
         PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
        
        stmt.setString(1, nome);
        stmt.setString(2, curso);
        stmt.setString(3, telefone);
        stmt.setString(4, data); // O formato deve ser YYYY-MM-DD
        stmt.setString(5, descricao);
        stmt.setString(6, sexo);
        stmt.setString(7, matricula);
        
        stmt.executeUpdate();

        // Gerar Matrícula Automática
        ResultSet rs = stmt.getGeneratedKeys();
        if (rs.next()) {
            int idGerado = rs.getInt(1);
            int anoAtual = java.time.LocalDate.now().getYear();
            // Formato: 2026 + 0000 + ID (Ex: 20260001)
            String matriculaFinal = String.format("%d%04d", anoAtual, idGerado);
            
            // Update para gravar a matrícula no aluno que acabamos de inserir
            String sqlUpdate = "UPDATE alunos SET matricula = ? WHERE id = ?";
            try (PreparedStatement stmtUpdate = conn.prepareStatement(sqlUpdate))
            {
                stmtUpdate.setString(1, matriculaFinal);
                stmtUpdate.setInt(2, idGerado);
                stmtUpdate.executeUpdate();
            }
            catch(Exception e9){
                System.out.println("Nemero de estudante ");
            }
            
        }
    }
}
    
    public ResultSet listarAlunos() throws SQLException {
    Connection conn2 = new ConexaoDB().conectar();
    // Buscamos todos os campos que você adicionou à base de dados
    String sql = "SELECT id, nome, curso, telefone, data_nascimento, sexo, matricula FROM alunos ORDER BY nome ASC";
    PreparedStatement stmt = conn2.prepareStatement(sql);
    return stmt.executeQuery();
}
    
    
    
    
}
