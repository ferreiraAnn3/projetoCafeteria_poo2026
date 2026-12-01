/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.bin;

/**
 *
 * @author ferre
 */
public class Pedido {
    private int id_pedido;
    private double total;
    private Mesa Mesa; // associação com a classe Mesa
    private Funcionario Funcionario; // associação com a classe Funcionario

    public int getId_pedido() {
        return id_pedido;
    }

    public void setId_pedido(int id_pedido) {
        this.id_pedido = id_pedido;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    // get e set das associações
    public Mesa getMesa() {
        return Mesa;
    }

    public void setMesa(Mesa Mesa) {
        this.Mesa = Mesa;
    }

    public Funcionario getFuncionario() {
        return Funcionario;
    }

    public void setFuncionario(Funcionario Funcionario) {
        this.Funcionario = Funcionario;
    }
    
    public int toint(){
        return id_pedido;
    }
    
    
}
