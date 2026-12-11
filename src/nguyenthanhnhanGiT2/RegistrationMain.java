


package nguyenthanhnhanGiT2;

import javax.swing.SwingUtilities;
import nguyenthanhnhanGiT2.swing.RegistrationFrame;

public class RegistrationMain {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            RegistrationFrame frame = new RegistrationFrame();

            frame.setVisible(true);

        });
    }
}
