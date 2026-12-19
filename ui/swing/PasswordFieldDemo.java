package ui.swing;

import javax.swing.*;

public class PasswordFieldDemo {
    public static void main(String[] args) {
        JFrame frame = FrameFactory.getFrame();
        JPasswordField pw = new JPasswordField("user Name");
        pw.setBounds(150,100,100,30);
        frame.add(pw);
    }
}
