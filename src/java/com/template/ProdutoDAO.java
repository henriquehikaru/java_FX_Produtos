/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.dao;

import model.Conexao;
import model.dto.ProdutoDTO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.sql.ResultSet;
import java.util.Scanner;

/**
 *
 * @author ra2457022
 */
public class ProdutoDAO {

    // Adiciona um produto (linha) a tabela produto no Banco de Dados
    public void cadastrarProduto(ProdutoDTO produto) {
        String sql = "INSERT INTO produto (descricao, categoria, preco) VALUES (?, ?, ?)";

        try (Connection c = new Conexao().conectaDB();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, produto.getDescricao());
            ps.setString(2, produto.getCategoria());
            ps.setDouble(3, produto.getPreco());
            ps.execute();

        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Erro ao cadastrar produto", e);
        }
    }

    // Exibe todo o conteudo da tabela produto no Banco de Dados
    public void selecionarProduto() {
        String sql = "SELECT * FROM produto";

        try (Connection c = new Conexao().conectaDB();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("");

            System.out.printf("%-5s %-20s %-15s %10s%n", "ID", "DESCRICAO", "CATEGORIA", "PRECO");
            System.out.println("-------------------------------------------------------------");

            while (rs.next()) {
                System.out.printf("%-5d %-20s %-15s R$ %10.2f%n",
                        rs.getInt("id_produto"),
                        rs.getString("descricao"),
                        rs.getString("categoria"),
                        rs.getDouble("preco"));
            }

        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Erro ao selecionar produtos", e);
        }
    }

    // Altera a linha de uma determinada linha na tabela produto
    public void alterarProduto(ProdutoDTO produto) {
        String sql = "UPDATE produto SET descricao = ?, categoria = ?, preco = ? WHERE id_produto = ?";

        try (Connection c = new Conexao().conectaDB();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(4, produto.getId_produto());
            ps.setString(1, produto.getDescricao());
            ps.setString(2, produto.getCategoria());
            ps.setDouble(3, produto.getPreco());
            ps.execute();

        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Erro ao alterar produto", e);
        }
    }

    // Apaga uma linha (cadastro) da tabela produto do Banco de Dados
    public void excluirProduto(ProdutoDTO produto) {
        String sql = "DELETE FROM produto WHERE id_produto = ?";

        try (Connection c = new Conexao().conectaDB();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, produto.getId_produto());
            ps.execute();
            System.out.println("Excluido com sucesso!");

        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Erro ao excluir produto", e);
        }
    }
}
