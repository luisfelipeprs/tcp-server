package src.app.server;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class SimpleServer {
  public static void main(String[] args) {
    int port = 8080;

    System.out.println("starting server in " + port + "...");

    try {
      ServerSocket serverSocket = new ServerSocket(port);
      System.out.println("server running! waiting connections...");

      while (true) {
        Socket clientSocket = serverSocket.accept();
        System.out.println("connection received from: " + clientSocket.getInetAddress());

        BufferedReader input = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));

        PrintWriter output = new PrintWriter(
            clientSocket.getOutputStream(),
            true // autoflush (envia na hora)
        );

        String messageReceived = input.readLine();
        System.out.println("messageReceived: " + messageReceived);
        
        String response = "RESPONSE ECHO: " + messageReceived;
        output.println("send " + response + "\n");
        
        clientSocket.close();
      }
    } catch (IOException e) {
      System.err.println("Error here " + e.getMessage());
      e.printStackTrace();
    }
  }
}