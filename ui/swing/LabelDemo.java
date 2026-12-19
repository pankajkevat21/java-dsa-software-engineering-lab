package ui.swing;

import  javax.swing.*;
public class LabelDemo {
    public static void main(String[] args) {
        JFrame frame =  FrameFactory.getFrame();
        JLabel lb1 = new JLabel("click me");
        lb1.setBounds(120,100,100,30);
        frame.add(lb1);
    }
}
