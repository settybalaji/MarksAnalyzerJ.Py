import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter marks separated by spaces: ");
        String[] marks = sc.nextLine().trim().split("\\s+");

        // Build command: python3 python/analyzer.py <marks...>
        List<String> cmd = new ArrayList<>();
        cmd.add("python3");          // use "python" on Windows
        cmd.add("python/analyzer.py");
        cmd.addAll(Arrays.asList(marks));

        ProcessBuilder pb = new ProcessBuilder(cmd);
        pb.redirectErrorStream(true);
        Process p = pb.start();

        System.out.println("\n--- Result from Python ---");
        try (BufferedReader r = new BufferedReader(new InputStreamReader(p.getInputStream()))) {
            String line;
            while ((line = r.readLine()) != null) System.out.println(line);
        }
        int code = p.waitFor();
        System.out.println("--------------------------");
        System.out.println("Python exited with code " + code);
    }
}
