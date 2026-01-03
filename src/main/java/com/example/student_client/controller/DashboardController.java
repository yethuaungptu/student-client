package com.example.student_client.controller;

import com.example.student_client.model.Student;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

public class DashboardController {

    private static final String API_URL = "http://localhost:8080/api/students";

    @FXML private TextField nameField;
    @FXML private TextField emailField;
    @FXML private TextField courseField;

    @FXML private TableView<Student> table;
    @FXML private TableColumn<Student, Long> idCol;
    @FXML private TableColumn<Student, String> nameCol;
    @FXML private TableColumn<Student, String> emailCol;
    @FXML private TableColumn<Student, String> courseCol;

    private final ObservableList<Student> students =
            FXCollections.observableArrayList();

    private final ObjectMapper mapper = new ObjectMapper();

    @FXML
    public void initialize() {
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        emailCol.setCellValueFactory(new PropertyValueFactory<>("email"));
        courseCol.setCellValueFactory(new PropertyValueFactory<>("course"));
        System.out.println(students);
        table.setItems(students);
        loadStudents();
    }

    // ---------------- READ (GET) ----------------
    private void loadStudents() {
        try {
            URL url = new URL(API_URL);
            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            con.setRequestMethod("GET");

            if (con.getResponseCode() == HttpURLConnection.HTTP_OK) {
                BufferedReader br =
                        new BufferedReader(new InputStreamReader(con.getInputStream()));

                StringBuilder response = new StringBuilder();
                String line;
                while ((line = br.readLine()) != null) {
                    response.append(line);
                }

                List<Student> list =
                        mapper.readValue(response.toString(),
                                new TypeReference<List<Student>>() {});

                students.setAll(list);
            }
            System.out.println(students);
            con.disconnect();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void reloadStudents() {
        loadStudents();
    }

    // ---------------- CREATE (POST) ----------------
    @FXML
    public void addStudent() {
        sendStudent("POST", null);
    }

    // ---------------- UPDATE (PUT) ----------------
    @FXML
    public void updateStudent() {
        Student selected = table.getSelectionModel().getSelectedItem();
        if (selected == null || selected.getId() == null) {
            System.out.println("No student selected or ID is null");
            return;
        }
//        if (selected != null) {
            sendStudent("PUT", selected.getId());
//        }
    }

    // ---------------- DELETE ----------------
    @FXML
    public void deleteStudent() {
        Student selected = table.getSelectionModel().getSelectedItem();
        if (selected == null || selected.getId() == null) {
            System.out.println("No student selected or ID is null");
            return;
        }
//        if (selected != null) {
            try {
                URL url = new URL(API_URL + "/" + selected.getId());
                HttpURLConnection con = (HttpURLConnection) url.openConnection();
                con.setRequestMethod("DELETE");
                con.getResponseCode();
                con.disconnect();
                loadStudents();
            } catch (Exception e) {
                e.printStackTrace();
            }
//        }
    }

    // ---------------- POST / PUT Helper ----------------
    private void sendStudent(String method, Long id) {
        try {
            Student s = new Student();
            s.setName(nameField.getText());
            s.setEmail(emailField.getText());
            s.setCourse(courseField.getText());

            String json = mapper.writeValueAsString(s);

            URL url = new URL(
                    method.equals("POST") ? API_URL : API_URL + "/" + id);

            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            con.setRequestMethod(method);
            con.setRequestProperty("Content-Type", "application/json");
            con.setDoOutput(true);

            try (OutputStream os = con.getOutputStream()) {
                os.write(json.getBytes());
            }

            con.getResponseCode();
            con.disconnect();
            loadStudents();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
