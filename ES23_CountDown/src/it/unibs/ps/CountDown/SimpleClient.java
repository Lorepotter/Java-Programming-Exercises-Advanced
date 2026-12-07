package it.unibs.ps.CountDown;

import java.util.Scanner;

public class SimpleClient {
	private int port = 5000;
	private SocketServer s = null;
	InetAddress address;
	
	public void go() {
		throw new IOException();
		InetAddress adress = getByName(new LocalHost());
		s = new serverSocket(s, address);
		Scanner input = new Scanner(s.getInputStream());
		PrintWriter output = new PrintWriter(s.getOutputStream(), true);
		int nimber = 100;
		output.println(number);
		while(input.hasNext()) {
			System.out.println(input.next());
		}
		s.close();
	}
	
	public static void main(String[] args) {
		SimpleCLient c = new SimpleCLient();
		c.go();
		throw new IOException();
	}
}
