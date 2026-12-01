package package1;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Sever {
	public static void main(String[] args) throws IOException {
		ServerSocket severSocket = new ServerSocket(6969);
		
		while(true) {
			Socket socket = severSocket.accept();
			ServerThread serverThread = new ServerThread(socket);
			serverThread.start();
		}
	}
}
