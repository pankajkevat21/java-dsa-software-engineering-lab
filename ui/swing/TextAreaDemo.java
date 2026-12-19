package ui.swing;

import javax.swing.*;
public class TextAreaDemo {
    public static void main(String[] args) {
        JFrame frame = FrameFactory.getFrame();
        JTextArea pw = new JTextArea("user Name");
        pw.setBounds(150,100,300,100);
        frame.add(pw);
    }
}
