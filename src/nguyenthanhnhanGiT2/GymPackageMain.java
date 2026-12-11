
package nguyenthanhnhanGiT2;

import javax.swing.SwingUtilities;
import nguyenthanhnhanGiT2.swing.GymPackageFrame;

public class GymPackageMain {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            GymPackageFrame frame = new GymPackageFrame();

            frame.setVisible(true);

        });
    }
}







