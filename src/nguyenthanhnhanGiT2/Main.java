package nguyenthanhnhanGiT2;

import javax.swing.SwingUtilities;
import nguyenthanhnhanGiT2.swing.MemberFrame;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            MemberFrame frame = new MemberFrame();

            frame.setVisible(true);

        });

    }
}