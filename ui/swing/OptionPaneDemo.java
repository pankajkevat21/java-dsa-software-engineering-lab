package ui.swing;

import javax.swing.*;
public class OptionPaneDemo {
    public static void main(String[] args) {
        JFrame frame = FrameFactory.getFrame();
        JOptionPane.showMessageDialog(frame,"Welcome");
        JOptionPane.showMessageDialog(frame, "Alert", "Warning", JOptionPane.WARNING_MESSAGE);        String name = JOptionPane.showInputDialog(frame,"Enter your name:");
        System.out.println(name);
    }
}
