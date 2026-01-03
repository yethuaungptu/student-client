package com.example.student_client.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class SidebarController {

    @FXML
    private Button dashboardBtn;

    @FXML
    private void initialize() {
        dashboardBtn.setOnAction(e ->
                System.out.println("Dashboard clicked"));
    }
}
