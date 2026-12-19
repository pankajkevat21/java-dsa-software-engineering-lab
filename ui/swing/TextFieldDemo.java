package ui.swing;

import javax.swing.*;

public class TextFieldDemo {
    public static void main(String[] args) {
        JFrame frame = FrameFactory.getFrame();
        JTextField tf = new JTextField("user Name");
        tf.setBounds(150,100,100,30);
        frame.add(tf);
    }
}
