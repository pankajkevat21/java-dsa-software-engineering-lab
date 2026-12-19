package ui.swing;

import javax.swing.*;

public class FrameFactory {

    private static JFrame frame;   // static (global access)
    private FrameFactory() {}

    public static JFrame getFrame() {
        if (frame == null) {
            frame = new JFrame("Reusable Frame");
            frame.setSize(400, 400);
            frame.setLayout(null);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setVisible(true);
        }
        return frame;
    }
}