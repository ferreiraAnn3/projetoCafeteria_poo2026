package model.dao;

import conexao.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import model.bin.ItemPedido;
import model.bin.Pedido;
import model.bin.Produto;

public class ItemPedidoDAO {

    public void create(ItemPedido item) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;

        try {
            String query = "INSERT INTO item_pedido(id_pedido, id_produto, quantidade) VALUES (?, ?, ?)";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, item.getPedido().getId_pedido());
            stmt.setInt(2, item.getProduto().getId_produto());
            stmt.setInt(3, item.getQuantidade());

            stmt.executeUpdate();
            atualizarTotalPedido(item.getPedido().getId_pedido());
            JOptionPane.showMessageDialog(null, "Item adicionado ao pedido!");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Erro ao adicionar item: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt);
        }
    }

    public ArrayList<ItemPedido> readPorPedido(int idPedido) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        ArrayList<ItemPedido> lista = new ArrayList<>();

        try {
            String query = "SELECT * FROM item_pedido WHERE id_pedido = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, idPedido);
            rs = stmt.executeQuery();

            ProdutoDAO produtoDao = new ProdutoDAO();
            Pedido pedido = new Pedido();
            pedido.setId_pedido(idPedido);

            while (rs.next()) {
                ItemPedido item = new ItemPedido();
                item.setPedido(pedido);
                item.setProduto(produtoDao.read(rs.getInt("id_produto")));
                item.setQuantidade(rs.getInt("quantidade"));
                lista.add(item);
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Erro ao consultar itens: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt, rs);
        }
        return lista;
    }

    public void destroy(ItemPedido item) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;

        try {
            String query = "DELETE FROM item_pedido WHERE id_pedido = ? AND id_produto = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, item.getPedido().getId_pedido());
            stmt.setInt(2, item.getProduto().getId_produto());

            stmt.executeUpdate();
            atualizarTotalPedido(item.getPedido().getId_pedido());
            JOptionPane.showMessageDialog(null, "Item removido!");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Erro ao remover item: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt);
        }
    }

    public void atualizarTotalPedido(int idPedido) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;

        try {
            String query = "UPDATE pedido p SET p.total = COALESCE(("
                    + "SELECT SUM(ip.quantidade * pr.preco) "
                    + "FROM item_pedido ip "
                    + "JOIN produto pr ON pr.id_produto = ip.id_produto "
                    + "WHERE ip.id_pedido = ?"
                    + "), 0) WHERE p.id_pedido = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, idPedido);
            stmt.setInt(2, idPedido);
            stmt.executeUpdate();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Erro ao atualizar total do pedido: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
}