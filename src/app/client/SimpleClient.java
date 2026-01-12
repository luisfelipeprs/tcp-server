package src.app.client;
import java.io.*;
import java.net.*;

public class SimpleClient {
    public static void main(String[] args) {
        String server = "localhost";
        int port = 8080;
        
        System.out.println("connecting to server " + server + ":" + port + "...");
        
        try {
            Socket socket = new Socket(server, port);
            System.out.println("connected!\n");
            
            PrintWriter output = new PrintWriter(
                socket.getOutputStream(),
                true
            );

            BufferedReader input = new BufferedReader(
                new InputStreamReader(socket.getInputStream())
            );
            
            String message = "hello server!";
            System.out.println("send: " + message);
            output.println(message);
            
            String response = input.readLine();
            System.out.println("received: " + response + "\n");
            
            socket.close();
            System.out.println("desconnected");
            
        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}