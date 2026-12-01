/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.dao;

import conexao.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import model.bin.Mesa;

/**
 *
 * @author ferre
 */
public class MesaDAO {
    public void create(Mesa m) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
    
        try {
            String query = "INSERT INTO mesa(numero) VALUES (?)";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, m.getNumero());

            stmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "Mesa cadastrada com sucesso!");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao cadastrar mesa. Erro: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
    
    public ArrayList<Mesa> read() {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        ArrayList<Mesa> listaMesa = new ArrayList();

        try {
            String query = "SELECT * FROM mesa";
            stmt = con.prepareStatement(query);

            rs = stmt.executeQuery();

            while (rs.next()) {
                Mesa m = new Mesa();
                m.setId_mesa(rs.getInt("id_mesa"));
                m.setNumero(rs.getInt("numero"));

                listaMesa.add(m);

            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao consultar mesas. Erro: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt, rs);
        }
        return listaMesa;
    }
    
    public Mesa read(int id) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            String query = "SELECT * FROM mesa WHERE id_mesa = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, id);

            rs = stmt.executeQuery();
            

            if (rs.next()) {
                Mesa m = new Mesa();
                m.setId_mesa(rs.getInt("id_mesa"));
                m.setNumero(rs.getInt("numero"));
               

                return m;

            }
        } 
        catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao consultar mesas. Erro: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt, rs);
        }
        return null;
    }
    
    public void update(Mesa m) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;

        try {
            String query = "UPDATE mesa"
                    + "SET numero = ?"
                    + "WHERE id_mesa = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, m.getNumero());
            stmt.setInt(2, m.getId_mesa());
            
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Mesa atualizado com sucesso!");
            }
        catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao editar mesa. Erro: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt);
        }     
    }
    
    public void destroy(Mesa m) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;

        try {
            String query = "DELETE FROM mesa WHERE id_mesa = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, m.getId_mesa());
            
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Mesa excluida com sucesso!");
            }
        catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao exlcuir mesa. Erro: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
}
