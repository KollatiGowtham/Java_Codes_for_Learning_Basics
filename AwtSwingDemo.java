import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class AwtSwingDemo {
    public static void main(String[] args) {
        JFrame frame = new JFrame("AWT and Swing Demo");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new FlowLayout());

        Label awtLabel = new Label("AWT Label: Enter text");
        frame.add(awtLabel);

        JTextField textField = new JTextField(20);
        frame.add(textField);

        JButton button = new JButton("Click Me");
        frame.add(button);

        JLabel messageLabel = new JLabel("Message will appear here");
        frame.add(messageLabel);

        button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String text = textField.getText();
                messageLabel.setText("You entered: " + text);
            }
        });

        frame.setVisible(true);
    }
}