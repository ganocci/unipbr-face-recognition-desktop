package br.gov.mma.facerec;

import br.gov.mma.facerec.db.DatabaseInitializer;
import br.gov.mma.facerec.ui.MainFrame;
import com.formdev.flatlaf.FlatLightLaf;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class MainApp {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(new FlatLightLaf());
            UIManager.put("Button.arc", 16);
            UIManager.put("Component.arc", 14);
            UIManager.put("TextComponent.arc", 14);
            UIManager.put("Component.focusWidth", 1);
        } catch (Exception e) {
            e.printStackTrace();
        }

        DatabaseInitializer.initialize();
        SwingUtilities.invokeLater(() -> new MainFrame().setVisible(true));
    }
}
