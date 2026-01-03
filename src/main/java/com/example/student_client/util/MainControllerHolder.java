package com.example.student_client.util;

import com.example.student_client.controller.MainController;

public class MainControllerHolder {

    private static MainController mainController;

    public static void set(MainController controller) {
        mainController = controller;
    }

    public static MainController get() {
        return mainController;
    }
}
