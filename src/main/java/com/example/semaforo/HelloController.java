package com.example.semaforo;


import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.util.Duration;

public class HelloController {

    @FXML
    private Circle luzVermelha;

    @FXML
    private Circle luzAmarela;

    @FXML
    private Circle luzVerde;

    @FXML
    private Button btnIniciar;

    @FXML
    private Button btnParar;

    private int estado = 0; // 0 = vermelho, 1 = amarelo, 2 = verde
    private Timeline timeline;

    @FXML
    public void initialize() {

        // Timeline muda o estado a cada 2 segundos
        timeline = new Timeline(
                new KeyFrame(Duration.seconds(2), e -> mudarCor())
        );
        timeline.setCycleCount(Timeline.INDEFINITE);

        resetarCores();
    }

    @FXML
    private void iniciar() {
        timeline.play();
    }

    @FXML
    private void parar() {
        timeline.stop();
        resetarCores();
    }

    private void mudarCor() {
        resetarCores();

        switch (estado) {
            case 0 -> luzVermelha.setFill(Color.RED);
            case 1 -> luzAmarela.setFill(Color.YELLOW);
            case 2 -> luzVerde.setFill(Color.GREEN);
        }

        estado = (estado + 1) % 3;
    }

    private void resetarCores() {
        luzVermelha.setFill(Color.GRAY);
        luzAmarela.setFill(Color.GRAY);
        luzVerde.setFill(Color.GRAY);
    }
}
