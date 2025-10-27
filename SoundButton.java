package org.example.practica_7;

import javafx.scene.control.Button;
import javafx.scene.media.AudioClip;

public class SoundButton extends Button {

    private AudioClip sonido;

    public SoundButton(String texto) {
        super(texto);
        setStyle("-fx-background-color: darkorange; -fx-text-fill: white; -fx-font-weight: bold;");
        setSound("file:sonidoButton.wav"); // Coloca tu archivo en la raíz del proyecto

        setOnMouseClicked(e -> reproducir());
        setOnMouseClicked(e -> reproducir());
    }

    public void setSound(String ruta) {
        sonido = new AudioClip(ruta);
    }

    public void reproducir() {
        if (sonido != null) sonido.play();
    }
}
