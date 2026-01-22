import javax.swing.*;

public class LibraryUI {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch (Exception e) {}

        SwingUtilities.invokeLater(() -> {
            new LibraryManagement();
        });
    }
}
