package it.unibs.ps.CountDown;
import java.io.IOException;
import java.net.*;

public class SimpleServer {
	private int port = 5000;
	private ServerSocket s = null;
	
	public void activate() {
		while(true) {
			try {
				s = new ServerSocket(5000);
				s.accept();
				ServerThread serverThread = new ServerThread(s);
			} catch(IOException e) {
				System.out.println("Non riesco a sentire sulla prota: "+port+".");
				System.exit(port);
			}
		}
		
	}
	public static void main(String[] args) {
		SimpleServer s = new SimpleServer();
		s.activate();
	}
}
