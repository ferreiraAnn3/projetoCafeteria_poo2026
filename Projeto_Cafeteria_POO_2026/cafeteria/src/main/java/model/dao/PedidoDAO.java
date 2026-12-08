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
import model.bin.Funcionario;
import model.bin.Mesa;
import model.bin.Pedido;

/**
 *
 * @author ferre
 */
public class PedidoDAO {

    public void create(Pedido p) {
        create(p, true);
    }

    public void create(Pedido p, boolean exibirMensagem) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            String query = "INSERT INTO pedido(total, id_mesa, id_funcionario) VALUES (?, ?, ?)";
            stmt = con.prepareStatement(query, java.sql.Statement.RETURN_GENERATED_KEYS);
            stmt.setDouble(1, p.getTotal());
            stmt.setInt(2, p.getMesa().getId_mesa());
            stmt.setInt(3, p.getFuncionario().getId_funcionario());

            stmt.executeUpdate();

            rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                p.setId_pedido(rs.getInt(1));
            }

            if (exibirMensagem) {
                JOptionPane.showMessageDialog(null, "Pedido feito com sucesso!");
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao realizar pedido. Erro: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt, rs);
        }
    }

    public ArrayList<Pedido> read() {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        ArrayList<Pedido> listaPedido = new ArrayList<>();

        try {
            String query = "SELECT * FROM pedido";
            stmt = con.prepareStatement(query);
            rs = stmt.executeQuery();

            while (rs.next()) {
                Pedido p = new Pedido();
                p.setId_pedido(rs.getInt("id_pedido"));
                p.setTotal(rs.getDouble("total"));

                int idMesa = rs.getInt("id_mesa");
                MesaDAO mesaDao = new MesaDAO();
                Mesa m = mesaDao.read(idMesa);
                p.setMesa(m);

                int idFuncionario = rs.getInt("id_funcionario");
                FuncionarioDAO funcDao = new FuncionarioDAO();
                Funcionario f = funcDao.read(idFuncionario);
                p.setFuncionario(f);

                listaPedido.add(p);
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao consultar pedido. Erro: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt, rs);
        }
        return listaPedido;
    }

    // Método para buscar um pedido específico pelo ID (necessário para o clique na tabela)
    public Pedido read(int idPedido) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        Pedido p = null;

        try {
            String query = "SELECT * FROM pedido WHERE id_pedido = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, idPedido);
            rs = stmt.executeQuery();

            if (rs.next()) {
                p = new Pedido();
                p.setId_pedido(rs.getInt("id_pedido"));
                p.setTotal(rs.getDouble("total"));

                int idMesa = rs.getInt("id_mesa");
                MesaDAO mesaDao = new MesaDAO();
                p.setMesa(mesaDao.read(idMesa));

                int idFuncionario = rs.getInt("id_funcionario");
                FuncionarioDAO funcDao = new FuncionarioDAO();
                p.setFuncionario(funcDao.read(idFuncionario));
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao buscar pedido por ID. Erro: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt, rs);
        }
        return p;
    }

    // Método para atualizar o pedido
    public void update(Pedido p) {
        update(p, true);
    }

    public void update(Pedido p, boolean exibirMensagem) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;

        try {
            String query = "UPDATE pedido SET total = ?, id_mesa = ?, id_funcionario = ? WHERE id_pedido = ?";
            stmt = con.prepareStatement(query);
            stmt.setDouble(1, p.getTotal());
            stmt.setInt(2, p.getMesa().getId_mesa());
            stmt.setInt(3, p.getFuncionario().getId_funcionario());
            stmt.setInt(4, p.getId_pedido());

            stmt.executeUpdate();
            if (exibirMensagem) {
                JOptionPane.showMessageDialog(null, "Pedido atualizado com sucesso!");
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao atualizar pedido. Erro: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt);
        }
    }

    // Método para excluir o pedido
    public void destroy(Pedido p) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;

        try {
            String query = "DELETE FROM pedido WHERE id_pedido = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, p.getId_pedido());

            stmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "Pedido excluído com sucesso!");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao excluir pedido. Erro: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
}