/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ass2;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;

import java.io.*;
import java.util.ArrayList;

/**
 *
 * @author hp
 */

public class StudentController implements EventHandler<ActionEvent> {

    // ===== FXML Elements =====
    @FXML private TextField nameField;
    @FXML private RadioButton maleRadio, femaleRadio;
    @FXML private ListView<String> availableList, selectedList;
    @FXML private Button moveButton, saveButton;
    @FXML private Label messageLabel;

    @FXML private ListView<String> studentsList;
    @FXML private BorderPane rootPane;

    // design
    @FXML private CheckBox boldCheck, italicCheck;
    @FXML private RadioButton redColor, greenColor, blueColor;
    @FXML private ComboBox<Integer> fontSizeCombo;
    @FXML private ColorPicker colorPicker;

    private ToggleGroup genderGroup = new ToggleGroup();
    private ToggleGroup colorGroup = new ToggleGroup();

    private ArrayList<Student> students = new ArrayList<>();

    String[] languages = {"Java", "Python", "JS", "PHP", "Scala"};

    // ===== Initialize =====
    @FXML
    public void initialize() {

        maleRadio.setToggleGroup(genderGroup);
        femaleRadio.setToggleGroup(genderGroup);

        redColor.setToggleGroup(colorGroup);
        greenColor.setToggleGroup(colorGroup);
        blueColor.setToggleGroup(colorGroup);

        availableList.setItems(FXCollections.observableArrayList(languages));
        availableList.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);

        fontSizeCombo.setItems(FXCollections.observableArrayList(10, 12, 14, 16, 20));
        fontSizeCombo.setValue(14);

        moveButton.setOnAction(this);
        saveButton.setOnAction(this);

        colorPicker.setOnAction(this);
        redColor.setOnAction(this);
        greenColor.setOnAction(this);
        blueColor.setOnAction(this);
    }

    // ===== Events =====
    @Override
    public void handle(ActionEvent event) {

        if (event.getSource() == moveButton) {
            moveLanguages();
        }

        if (event.getSource() == saveButton) {
            saveStudent();
        }

        applyStyle();
    }

    // ===== Save Student =====
    private void saveStudent() {

        if (!validate()) {
            messageLabel.setText("Name and Gender required");
            return;
        }

        String gender = maleRadio.isSelected() ? "male" : "female";

        Student s = new Student(nameField.getText(), gender);
        s.setProgrammingLanguages(new ArrayList<>(selectedList.getItems()));

        students.add(s);
        studentsList.getItems().add(s.toString());

        clearForm();
    }

    // ===== Validation =====
    private boolean validate() {
        return !nameField.getText().isBlank()
                && genderGroup.getSelectedToggle() != null;
    }

    // ===== Move Languages =====
    private void moveLanguages() {
        ObservableList<String> selected =
                availableList.getSelectionModel().getSelectedItems();

        selectedList.getItems().addAll(selected);
        availableList.getItems().removeAll(selected);
    }

    // ===== Clear Form =====
    private void clearForm() {
        nameField.clear();
        maleRadio.setSelected(false);
        femaleRadio.setSelected(false);
        selectedList.getItems().clear();
        availableList.setItems(FXCollections.observableArrayList(languages));
    }

    // ===== Styling =====
    private void applyStyle() {

        String color = "white";

        if (redColor.isSelected()) color = "red";
        if (greenColor.isSelected()) color = "green";
        if (blueColor.isSelected()) color = "blue";

        rootPane.setStyle(
                "-fx-font-weight:" + (boldCheck.isSelected() ? "bold" : "normal") + ";" +
                "-fx-font-style:" + (italicCheck.isSelected() ? "italic" : "normal") + ";" +
                "-fx-font-size:" + fontSizeCombo.getValue() + "px;" +
                "-fx-background-color:" + color + ";"
        );
    }
}
    

