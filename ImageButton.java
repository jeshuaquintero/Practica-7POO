package org.example.practica_7;

import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class ImageButton extends Button {

    public ImageButton(String rutaImagen) {
        Image imagen = new Image("file:fim-logo.png", 60, 60, true, true);
        setGraphic(new ImageView(imagen));
        setStyle("-fx-background-color: lightgray;");
    }
}
