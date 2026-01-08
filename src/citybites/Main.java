package citybites;

import citybites.ui.RegistrationFrame;

public class Main {
    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> {
            new RegistrationFrame(null).setVisible(true);
        });
    }
}


