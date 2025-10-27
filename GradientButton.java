package org.example.practica_7;

import javafx.scene.control.Button;

public class GradientButton extends Button {

    public GradientButton(String texto) {
        super(texto);
        setStyle("-fx-background-color: linear-gradient(to right, #ff7e5f, #feb47b);" +
                "-fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 10 20;");
    }
}
