/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.dao;

import conexao.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import java.sql.ResultSet;
import model.bin.Funcionario;

/**
 *
 * @author ferre
 */
public class FuncionarioDAO {

    public void create(Funcionario f) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;

        try {
            String query = "INSERT INTO funcionario(nome, cargo, salario) VALUES (?, ?, ?)";
            stmt = con.prepareStatement(query);
            stmt.setString(1, f.getNome());
            stmt.setString(2, f.getCargo());
            stmt.setDouble(3, f.getSalario());

            stmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "Funcionário cadastrado com sucesso!");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao cadastrar funcionário. Erro: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt);
        }
    }

    public ArrayList<Funcionario> read() {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        ArrayList<Funcionario> listaFuncionarios = new ArrayList();

        try {
            String query = "SELECT * FROM funcionario";
            stmt = con.prepareStatement(query);

            rs = stmt.executeQuery();

            while (rs.next()) {
                Funcionario f = new Funcionario();
                f.setId_funcionario(rs.getInt("id_funcionario"));
                f.setNome(rs.getString("nome"));
                f.setCargo(rs.getString("cargo"));
                f.setSalario(rs.getDouble("salario"));

                listaFuncionarios.add(f);

            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao consultar funcionários. Erro: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt, rs);
        }
        return listaFuncionarios;
    }

    public Funcionario read(int id) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            String query = "SELECT * FROM funcionario WHERE id_funcionario = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, id);

            rs = stmt.executeQuery();

            if (rs.next()) {
                Funcionario f = new Funcionario();
                f.setId_funcionario(rs.getInt("id_funcionario"));
                f.setNome(rs.getString("nome"));
                f.setCargo(rs.getString("cargo"));
                f.setSalario(rs.getDouble("salario"));

                return f;

            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao consultar funcionários. Erro: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt, rs);
        }
        return null;
    }

    public void update(Funcionario f) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;

        try {
            String query = "UPDATE funcionario "
                    + "SET nome = ?, cargo = ?, salario = ? "
                    + "WHERE id_funcionario = ?";
            stmt = con.prepareStatement(query);
            stmt.setString(1, f.getNome());
            stmt.setString(2, f.getCargo());
            stmt.setDouble(3, f.getSalario());
            stmt.setInt(4, f.getId_funcionario());

            stmt.executeUpdate();

            JOptionPane.showMessageDialog(null, "Funcionário atualizado com sucesso!");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao editar funcionário. Erro: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt);
        }
    }

    public void destroy(Funcionario f) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;

        try {
            String query = "DELETE FROM funcionario WHERE id_funcionario = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, f.getId_funcionario());

            stmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "Funcionário excluído com sucesso!");
        } catch (SQLException ex) {
            if (ex.getErrorCode() == 1451) {
                JOptionPane.showMessageDialog(
                        null,
                        "Não é possível excluir este funcionário porque existem pedidos associados a ele. Edite ou exclua os pedidos vinculados antes de tentar novamente."
                );
            } else {
                JOptionPane.showMessageDialog(null, "Falha ao excluir funcionário. Erro: " + ex.getMessage());
            }
        } finally {
            Conexao.fecharConexao(con, stmt);

        }
    }
}
