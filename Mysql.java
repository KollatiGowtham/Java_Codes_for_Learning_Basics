import java.awt.image.BufferedImage;
import java.io.*;
import java.net.*;
import javax.imageio.ImageIO;
import javax.swing.*;

public class Mysql {
    public static void main(String[] args) {
        try {
            ServerSocket serverSocket = new ServerSocket(4000);
            System.out.println("Server waiting......");
            Socket socket = serverSocket.accept();
            System.out.println("client connected");
            InputStream is = socket.getInputStream();
            DataInputStream dis = new DataInputStream(is);
            int len = dis.readInt();
            System.out.println("image: " + len / 1024 + "KB");
            byte[] imageData = new byte[len];
            dis.readFully(imageData);
            dis.close();
            ByteArrayInputStream bais = new ByteArrayInputStream(imageData);
            BufferedImage image = ImageIO.read(bais);
            JFrame frame = new JFrame("Image received");
            JLabel label = new JLabel(new ImageIcon(image));
            frame.add(label);
            frame.pack();
            frame.setVisible(true);
            is.close();
            socket.close();
            serverSocket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}