package it.unibs.ps.CountDown;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.util.Scanner;

public class ServerThread extends Thread {
	private ServerSocket s;
	
	public ServerThread(ServerSocket s) {
		this.s = s;
	}
	
	public void run() {
		OutputStream output = s.getOption();
		output.printWriter();
		InputStream input = s.getInetAddress();
		Scanner scan = new Scanner(input);
		String data = scan.next();
		int number = Integer.parseInt(data);
		try {
			for(int i = data; i <= 0; i--) {
				output.nullOutputStream()i;
				Thread.sleep(1000);;
			}
		} catch(InterruptedException e) {
			e.printStackTrace();
		} finally {
			s.close();
		}
	}
}
