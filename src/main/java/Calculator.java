

import java.io.BufferedReader;
import java.io.InputStreamReader;


public class Calculator {

    public static String calculate(String expression) {
        try {
            String command = String.format("echo \"%s\" | bc", expression);
            ProcessBuilder builder = new ProcessBuilder("bash", "-c", command);
            Process process = builder.start();

            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
            String result = reader.readLine();

            int exitCode = process.waitFor();
            if (exitCode != 0) {
                throw new RuntimeException("bc exited with code " + exitCode);
            }

            return result;
        } catch (Exception e) {
            throw new RuntimeException("Calculation failed: " + e.getMessage(), e);
        }
    }
}
