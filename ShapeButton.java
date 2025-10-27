package org.example.practica_7;

import javafx.scene.control.Button;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.scene.shape.Shape;

public class ShapeButton extends Button {

    public ShapeButton(String texto) {
        super(texto);
        setShapeCircular();
        setStyle("-fx-background-color: teal; -fx-text-fill: white;");
    }

    public void setShapeCircular() {
        Shape shape = new Circle(40);
        setShape(shape);
        setMinSize(80, 80);
        setMaxSize(80, 80);
    }

    public void setShapeRectangular() {
        Shape shape = new Rectangle(100, 50);
        setShape(shape);
        setMinSize(100, 50);
    }
}
