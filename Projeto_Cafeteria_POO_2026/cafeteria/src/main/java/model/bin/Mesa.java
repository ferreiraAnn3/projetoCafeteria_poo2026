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
public class Mesa {
    //atributos
    private int id_mesa;
    private int numero;
    
    //getters e setters
    public int getId_mesa() {
        return id_mesa;
    }

    public void setId_mesa(int id_mesa) {
        this.id_mesa = id_mesa;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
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
        Mesa mesa = (Mesa) obj;
        return this.id_mesa == mesa.id_mesa; // visto que id é um identificador único para o Genero
    }

    @Override
    public int hashCode() {
        return Objects.hash(id_mesa); // Utiliza o mesmo campo de comparação
    }
    
    @Override
    public String toString() {
        return "Mesa " + numero;
    }
    
}
