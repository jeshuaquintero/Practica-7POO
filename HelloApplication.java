package org.example.practica_7;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

import javafx.scene.layout.HBox;

public class HelloApplication extends Application {

    @Override
    public void start(Stage stage) {
        // Crear cada tipo de botón
        ShapeButton shapeBtn = new ShapeButton("Forma Circular");
        SoundButton soundBtn = new SoundButton("Botón con Sonido");
        ImageButton imageBtn = new ImageButton("file:imagen.png"); // coloca una imagen en tu carpeta del proyecto
        AnimatedButton animatedBtn = new AnimatedButton("Botón Animado");
        GradientButton gradientBtn = new GradientButton("Botón Degradado");

        // Organizar los botones en un contenedor horizontal
        HBox root = new HBox(15, shapeBtn, soundBtn, imageBtn, animatedBtn, gradientBtn);
        root.setStyle("-fx-padding: 20; -fx-alignment: center; -fx-background-color: #222;");

        Scene scene = new Scene(root, 900, 200);
        stage.setTitle("Demostración de Herencia en Botones");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}