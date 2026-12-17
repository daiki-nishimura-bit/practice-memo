package com.example;

import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.TextArea;
import javafx.scene.layout.StackPane;

import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Label;


public class MainController {

    @FXML
    private TextArea textField;

    @FXML
    private Label statusLabel;

    @FXML
    private void saveText() {
        String text = textField.getText();

        try {
            Files.writeString(
                Path.of("note.txt"),
                text
            );

            statusLabel.setText("保存しました！");

            System.out.println("保存しました！");

        } catch (IOException e) {
            statusLabel.setText("保存に失敗しました。");
            e.printStackTrace();
        }

    }

    @FXML
    private void deleteText() {

        try {
            Files.deleteIfExists(Path.of("note.txt"));

            textField.clear();

            System.out.println("削除しました！");

        } catch (IOException e) {
            e.printStackTrace();
            return;
        }

            if (memoStage != null) {
                memoStage.close();
                memoStage = null;
            }
    }
    @FXML
    private void showMemo() {

        try {
            String memo = Files.readString(
                Path.of("note.txt")
            );

            memoStage = new Stage();

            Label label = new Label(memo);
            label.setText(memo);
            label.setStyle("-fx-font-size: 30px;");
            label.setPadding(new Insets(15));
            label.setWrapText(true);
            label.setAlignment(Pos.CENTER);
            label.setMaxWidth(Double.MAX_VALUE);

            StackPane root = new StackPane(label);

            root.setPrefWidth(300);
            root.setMinWidth(300);

            memoStage.setScene(new Scene(root));
            memoStage.sizeToScene();
            memoStage.setMinWidth(300);

            memoStage.setTitle("保存したメモ");
            memoStage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private Stage memoStage;
}
