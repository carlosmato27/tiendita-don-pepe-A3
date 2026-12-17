package com.tienditadonpepe;

/** Arranque sin módulo JavaFX en el module-path. */
public final class Launcher {
    private Launcher() {
    }

    public static void main(String[] args) {
        javafx.application.Application.launch(App.class, args);
    }
}
