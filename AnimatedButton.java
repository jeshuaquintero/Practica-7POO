package org.example.practica_7;

import javafx.animation.ScaleTransition;
import javafx.scene.control.Button;
import javafx.util.Duration;

public class AnimatedButton extends Button {

    public AnimatedButton(String texto) {
        super(texto);
        setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-weight: bold;");
        agregarAnimacion();
    }

    private void agregarAnimacion() {
        ScaleTransition st = new ScaleTransition(Duration.millis(200), this);
        setOnMouseClicked(e -> {
            st.setToX(1.2);
            st.setToY(1.2);
            st.playFromStart();
        });
        setOnMouseExited(e -> {
            st.setToX(1.0);
            st.setToY(1.0);
            st.playFromStart();
        });
    }
}