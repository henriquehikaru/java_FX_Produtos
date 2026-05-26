package com.template;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;

public class MainController
{
    @FXML private Button btnSalvar;
    @FXML private TextField txtDescricao;
    @FXML private TextField txtCategoria;
    @FXML private TextField txtPreco;
    @FXML private TableView<model.dto.ProdutoDTO> tblProduto;
    @FXML private TableColumn<model.dto.ProdutoDTO, Integer> colId;
    @FXML private TableColumn<model.dto.ProdutoDTO, String> colDescricao;
    @FXML private TableColumn<model.dto.ProdutoDTO, String> colCategoria;
    @FXML private TableColumn<model.dto.ProdutoDTO, Integer> colPreco;
    
    @FXML
    private void initialize()
    {
        System.out.println("FXML loaded successfully!");
    }
}