/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.p1;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 *
 * @author hellena
 */
public class Pagamento {
    private int id;
    private int idMorador;
    private double valor;
    private String data;
    private String mesReferencia;
    private String status;

    public void registrarPagamento(Pagamento p) {
    String sql = "INSERT INTO pagamentos (id_morador, valor, data_pagamento, mes_referencia, status) VALUES (?, ?, CURDATE(), ?, ?)";
    
    try (Connection conn = new ConexaoDB().conectar();
         PreparedStatement stmt = conn.prepareStatement(sql)) {
        
        stmt.setInt(1, p.getIdMorador());
        stmt.setDouble(2, p.getValor());
        stmt.setString(3, p.getMesReferencia());
        stmt.setString(4, p.getStatus());
        
        stmt.executeUpdate();
        JOptionPane.showMessageDialog(null, "Pagamento registrado com sucesso!");
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Erro ao pagar: " + e.getMessage());
    }
        }
    
    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdMorador() {
        return idMorador;
    }

    public void setIdMorador(int idMorador) {
        this.idMorador = idMorador;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String getMesReferencia() {
        return mesReferencia;
    }

    public void setMesReferencia(String mesReferencia) {
        this.mesReferencia = mesReferencia;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    
}
