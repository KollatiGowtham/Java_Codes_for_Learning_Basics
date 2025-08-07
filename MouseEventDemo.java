import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class MouseEventDemo extends JFrame implements MouseListener {
    JLabel label;

    MouseEventDemo() {
        setTitle("Mouse Event Demo");
        setSize(400, 300);
        setLayout(new FlowLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        label = new JLabel("Perform Mouse Actions");
        label.setFont(new Font("Arial", Font.BOLD, 16));
        add(label);

        addMouseListener(this);

        setVisible(true);
    }

    public void mouseClicked(MouseEvent e) {
        label.setText("Mouse Clicked at (" + e.getX() + ", " + e.getY() + ")");
    }

    public void mousePressed(MouseEvent e) {
        label.setText("Mouse Pressed");
    }

    public void mouseReleased(MouseEvent e) {
        label.setText("Mouse Released");
    }

    public void mouseEntered(MouseEvent e) {
        label.setText("Mouse Entered the Frame");
    }

    public void mouseExited(MouseEvent e) {
        label.setText("Mouse Exited the Frame");
    }

    public static void main(String[] args) {
        new MouseEventDemo();
    }
}
