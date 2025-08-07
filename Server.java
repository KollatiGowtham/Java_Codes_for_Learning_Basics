import java.awt.image.BufferedImage;
import java.io.*;
import java.net.*;
import javax.imageio.ImageIO;
import javax.swing.*;

public class Server {
    public static void main(String[] args) {
        try {
            // Create a server socket to listen for incoming connections on port 4000
            ServerSocket serverSocket = new ServerSocket(4000);
            System.out.println("Server waiting for image...");
            // Accept a client connection
            Socket socket = serverSocket.accept();
            System.out.println("Client connected.");
            // Read the image data from the client
            InputStream is = socket.getInputStream();
            DataInputStream dis = new DataInputStream(is);
            int len = dis.readInt();
            System.out.println("Image size: " + len / 1024 + "KB");
            byte[] imageData = new byte[len];
            dis.readFully(imageData);
            dis.close();
            // Create a BufferedImage from the image data
            ByteArrayInputStream bais = new ByteArrayInputStream(imageData);
            BufferedImage image = ImageIO.read(bais);
            // Display the image using Swing
            JFrame frame = new JFrame("Image Received");
            JLabel label = new JLabel(new ImageIcon(image));
            frame.add(label);
            frame.pack();
            frame.setVisible(true);
            // Close the input stream, socket, and server socket
            is.close();
            socket.close();
            serverSocket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}