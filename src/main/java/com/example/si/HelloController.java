package com.example.si;

import com.example.si.Algorytmy.Progresywny;
import com.example.si.Algorytmy.Regresywny;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class HelloController {
    private Stage stage;

    @FXML
    private ChoiceBox<String> celChoiceBox;

    public void setStage(Stage stage) {
        this.stage = stage;
    }

    @FXML
    private TextField regulyFilePathField;

    @FXML
    private TextField faktyFilePathField;

    @FXML
    private TextArea factsTextArea;


    private List<String> facts = new ArrayList<>();


    private List<String> availableGoals = new ArrayList<>();


    @FXML
    private void wczytajReguly(ActionEvent event) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Wczytaj reguły");

        fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("Pliki tekstowe", "*.txt"),
                new FileChooser.ExtensionFilter("Wszystkie pliki", "*.*")
        );

        File selectedFile = fileChooser.showOpenDialog(stage);
        if (selectedFile != null) {
            String filePath = selectedFile.getAbsolutePath();
            regulyFilePathField.setText(filePath);
            System.out.println("Wybrano plik: " + filePath);


            availableGoals.clear();
            Regresywny reg = new Regresywny();
            reg.loadFactSet(faktyFilePathField.getText());
            reg.loadKnowledgeBaseSet(regulyFilePathField.getText());
            availableGoals = reg.returnHeadsOfRulesSet();
            updateGoalChoices();
        } else {
            System.out.println("Nie wybrano żadnego pliku.");
        }
    }


    private void updateGoalChoices() {
        ObservableList<String> choices = FXCollections.observableArrayList(availableGoals);
        celChoiceBox.setItems(choices);
    }


    @FXML
    private void wczytajFakty(ActionEvent event) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Wczytaj fakty");

        fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("Pliki tekstowe", "*.txt"),
                new FileChooser.ExtensionFilter("Wszystkie pliki", "*.*")
        );

        File selectedFile = fileChooser.showOpenDialog(stage);
        if (selectedFile != null) {
            String filePath = selectedFile.getAbsolutePath();
            faktyFilePathField.setText(filePath);
            loadFactsFromFile(filePath);
            System.out.println("Wybrano plik: " + filePath);
        } else {
            System.out.println("Nie wybrano żadnego pliku.");
        }
    }


    private void loadFactsFromFile(String filePath) {
        facts.clear();
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                facts.add(line);
            }
            displayFacts();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    private void displayFacts() {
        factsTextArea.clear();
        for (String fact : facts) {
            factsTextArea.appendText(fact + "\n");
        }
    }


    @FXML
    private void generujFakty(ActionEvent event) {
        List<String> newFacts = generateNewFacts();
        facts.addAll(newFacts);
        displayFacts();

        Progresywny progresywny = new Progresywny();
        try {
            progresywny.loadFactSet(faktyFilePathField.getText());
            progresywny.loadKnowledgeBaseSet(regulyFilePathField.getText());
            facts = progresywny.execute();
            System.out.println();
            System.out.println();
            StringBuilder sb = new StringBuilder();
            facts.forEach(a -> sb.append(a).append(" "));
            factsTextArea.setText(sb.toString());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


    private List<String> generateNewFacts() {
        List<String> newFacts = new ArrayList<>();
        Progresywny progresywny = new Progresywny();
        newFacts.add("Nowy fakt 1");
        newFacts.add("Nowy fakt 2");
        newFacts.add("Nowy fakt 3");
        newFacts = progresywny.execute();

        return newFacts;
    }


    @FXML
    private void zamknij(ActionEvent event) {
        Platform.exit();
    }


    @FXML
    private void autorzy() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Autorzy:");
        alert.setHeaderText(null);
        alert.setContentText("Program stworzony przez: Amelia Kucharz, Piotr Kula, Kinga Łopata :>");
        alert.showAndWait();
    }


    @FXML
    private void sprawdzCel() {
        Regresywny reg = new Regresywny();
        reg.loadFactSet(faktyFilePathField.getText());
        reg.loadKnowledgeBaseSet(regulyFilePathField.getText());
        if (celChoiceBox != null && reg.execute(celChoiceBox.getValue())) {
            factsTextArea.setText("Cel może zostać osiągnięty! :)");
        } else {
            factsTextArea.setText("Cel nie może zostać osiągnięty :(");
        }
    }
}
