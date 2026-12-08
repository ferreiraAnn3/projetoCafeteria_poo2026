/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.bin;

import java.util.Objects;

/**
 *
 * @author ferre
 */
public class Produto {
    //Atributos
    private int id_produto;
    private String nome;
    private double preco;
    private String categoria;
    private String descricao;
    
    //getters e setters

    public int getId_produto() {
        return id_produto;
    }

    public void setId_produto(int id_produto) {
        this.id_produto = id_produto;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
    
     /* Os dois próximos métodos abaixo servem para poder comparar o Gênero do 
       meuFilme (na TelaFilme com os objetos de Gênero do combobox de Gênero */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Produto produto = (Produto) obj;
        return this.id_produto == produto.id_produto; // visto que id é um identificador único para o Genero
    }

    @Override
    public int hashCode() {
        return Objects.hash(id_produto); // Utiliza o mesmo campo de comparação
    }
    
    @Override
    public String toString() {
        return nome;
    }
}
