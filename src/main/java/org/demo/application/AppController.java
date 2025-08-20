package org.demo.application;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import java.net.URL;
import java.util.Objects;
import java.util.ResourceBundle;

public class AppController implements Initializable {
    @FXML
    protected Button btRequest;
    @FXML
    protected TextField txBook;
    @FXML
    protected TextArea txResult;



    //@FXML
    /*public void RequestButton() {
        String book = txBook.getText();
        String request = "Book Name: "+book;
        if ((Objects.equals(book, ""))) {
            txResult.setText("");
            request = "";
        }
        txResult.setText(request);

    }*/


    @FXML
    public void RequestButton() {
        String book = txBook.getText().trim();

        if (book.isEmpty()) {
            txResult.setText("Por favor, insira o nome de um livro.");
            return;
        }

        try {
            SearchBook searchBook = new SearchBook();
            String encodedBookName = java.net.URLEncoder.encode(book, java.nio.charset.StandardCharsets.UTF_8);
            Book result = searchBook.searchBook(encodedBookName);

            if (result.items() == null || result.items().isEmpty()) {
                txResult.setText("Nenhum resultado encontrado.");
                return;
            }

            var info = result.items().getFirst().volumeInfo;

            StringBuilder builder = new StringBuilder();
            builder.append("Título: ").append(info.title).append("\n");
            builder.append("Editora: ").append(info.publisher).append(" (").append(info.publishedDate).append(")\n");
            builder.append("Idioma: ").append(info.language).append("\n");

            if (info.categories != null && !info.categories.isEmpty()) {
                builder.append("🏷️ Categorias: ").append(String.join(", ", info.categories)).append("\n");
            }

            if (info.authors != null && !info.authors.isEmpty()) {
                builder.append("\n✍️ Autor(es):\n");
                info.authors.forEach(author -> builder.append(" - ").append(author).append("\n"));
            }

            builder.append("\n📝 Descrição:\n").append(info.description != null ? info.description : "Sem descrição disponível.");

            txResult.setText(builder.toString());

        } catch (Exception e) {
            txResult.setText("Erro ao buscar livro: " + e.getMessage());
        }
    }


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {


        txBook.setOnMouseEntered(event -> txBook.setPromptText(""));
        txBook.setOnMouseExited(event -> txBook.setPromptText("Search Book"));


    }


}