package javaTraining;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JTextField;

public class SampleForm {

    public static void main(String[] args) {
        var frame = new JFrame("test");
        frame.setSize(500, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        var t1 = new JTextField();
        frame.add("North", t1);

        var t2 = new JTextField();
        frame.add("South", t2);

        var button = new JButton("A");
        frame.add(button);

        button.addActionListener(ae ->
                t2.setText(t1.getText().toUpperCase()));
        frame.setVisible(true);
    }
}
