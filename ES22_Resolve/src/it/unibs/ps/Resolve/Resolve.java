package it.unibs.ps.Resolve;
import java.io.File;
import java.io.FileNotFoundException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Resolve {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Inserisci il nome del file: ");
        String fileName = scan.nextLine();
        scan.close();
        List<String> hostNames = readHostName(fileName);
        for (String name : hostNames) {
            System.out.println("Hostname: " + name);
        }
        ExecutorService executor = Executors.newFixedThreadPool(hostNames.size());
        List<Future<InetAddress>> futures = new ArrayList<>();
        for (String name : hostNames) {
            ResolveTask task = new ResolveTask(name);
            Future<InetAddress> future = executor.submit(task);
            futures.add(future);
        }
        executor.shutdown();
        try {
            for (Future<InetAddress> future : futures) {
                InetAddress address = future.get();
                System.out.println("Indirizzo IP: " + address.getHostAddress());
            }
        } catch (InterruptedException e) {
            System.out.println("Errore durante la risoluzione dell'indirizzo!");
            e.printStackTrace();
        } catch (ExecutionException e) {
            System.out.println("Errore durante la risoluzione dell'indirizzo!");
            e.printStackTrace();
        }
    }

    private static List<String> readHostName(String fileName) {
        List<String> hostNames = new ArrayList<>();
        File inputFile = new File(fileName);
        try (Scanner scanner = new Scanner(inputFile)) {
            while (scanner.hasNext()) {
                String address = scanner.nextLine();
                hostNames.add(address);
            }
        } catch (FileNotFoundException e) {
            System.out.println("File non trovato: " + fileName);
            e.printStackTrace();
        }
        return hostNames;
    }

    private static class ResolveTask implements Callable<InetAddress> {
        private final String hostName;

        public ResolveTask(String hostName) {
            this.hostName = hostName;
        }

        @Override
        public InetAddress call() {
            try {
                return InetAddress.getByName(hostName);
            } catch (UnknownHostException e) {
                System.out.println("Host sconosciuto: " + hostName);
                return null;
            }
        }
    }
}
