/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMain.java to edit this template
 */
package todolist;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class TodoList extends Application {

    private ListView<String> taskList;
    private TextField taskInput;

    @Override
    public void start(Stage primaryStage) {
        taskList = new ListView<>();
        taskList.setPrefHeight(300);

        taskInput = new TextField();
        taskInput.setPromptText("Enter new task");

        Button addButton = new Button("Add Task");
        Button deleteButton = new Button("Delete Selected");
        Button clearButton = new Button("Clear All");

        addButton.setOnAction(e -> addTask());
        deleteButton.setOnAction(e -> deleteTask());
        clearButton.setOnAction(e -> clearAllTasks());

        HBox buttonBox = new HBox(10, addButton, deleteButton, clearButton);
        VBox root = new VBox(15, taskList, taskInput, buttonBox);
        root.setStyle("-fx-padding: 20px;");

        Scene scene = new Scene(root, 400, 450);
        primaryStage.setTitle("To-Do List");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void addTask() {
        String task = taskInput.getText().trim();
        if (!task.isEmpty()) {
            taskList.getItems().add(task);
            taskInput.clear();
        }
    }

    private void deleteTask() {
        String selected = taskList.getSelectionModel().getSelectedItem();
        if (selected != null) {
            taskList.getItems().remove(selected);
        }
    }

    private void clearAllTasks() {
        taskList.getItems().clear();
    }

    public static void main(String[] args) {
        launch(args);
    }
}