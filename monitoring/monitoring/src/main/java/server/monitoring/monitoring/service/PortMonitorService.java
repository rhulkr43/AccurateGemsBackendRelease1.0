package server.monitoring.monitoring.service;

import java.io.IOException;
import java.net.Socket;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

@Service
public class PortMonitorService {

    private final Map<String, String> portCommandMap = new HashMap<String, String>() {{
        put("9000", "nohup java "
                + " -Djava.io.tmpdir=/home/prodaccurategems/public_html/Login_9000/uploads/profiler "
                + " -Djava.library.path=/home/prodaccurategems/public_html/Login_9000/uploads/profiler "
                + " -jar /home/prodaccurategems/public_html/Login_9000/Gemeston-0.0.1-SNAPSHOT.jar convert ");

        put("9001", "nohup java -jar /home/prodaccurategems/public_html/Category_9001/Gemeston-0.0.1-SNAPSHOT.jar ");
        put("9002", "nohup java -jar /home/prodaccurategems/public_html/Sub_Category_9002/Gemeston-0.0.1-SNAPSHOT.jar ");
        put("9003", "nohup java -jar /home/prodaccurategems/public_html/Advance_9003/Gemeston-0.0.1-SNAPSHOT.jar ");
        put("9004", "nohup java -jar /home/prodaccurategems/public_html/Sub_Sub_Category_9004/Gemeston-0.0.1-SNAPSHOT.jar ");
        put("9005", "nohup java "
                + " -Djava.io.tmpdir=/home/prodaccurategems/public_html/PRODUCT_9005/uploads/products "
                + " -Djava.library.path=/home/prodaccurategems/public_html/PRODUCT_9005/uploads/products "
                + " -jar /home/prodaccurategems/public_html/PRODUCT_9005/Gemeston-0.0.1-SNAPSHOT.jar convert ");
        put("9006", "nohup java "
                + " -Djava.io.tmpdir=/home/prodaccurategems/public_html/Shape_9006/uploads/products "
                + " -Djava.library.path=/home/prodaccurategems/public_html/Shape_9006/uploads/products "
                + " -jar /home/prodaccurategems/public_html/Shape_9006/Gemeston-0.0.1-SNAPSHOT.jar convert ");
        put("9008", "nohup java -jar /home/prodaccurategems/public_html/CART_9008/Gemeston-0.0.1-SNAPSHOT.jar ");
        put("9009", "nohup java -jar /home/prodaccurategems/public_html/ORDER_9009/Gemeston-0.0.1-SNAPSHOT.jar ");
        put("9010", "nohup java -jar /home/prodaccurategems/public_html/Certificate_9010/certificate-0.0.1-SNAPSHOT.jar ");
    }};

    public Map<String, String> validatePorts() {
        Map<String, String> statusMap = new HashMap<>();
        String currentDate = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());

        for (Map.Entry<String, String> entry : portCommandMap.entrySet()) {
            String port = entry.getKey();
            String baseCommand = entry.getValue();

            if (isPortOpen("localhost", Integer.parseInt(port))) {
                statusMap.put(port, "Running");
            } else {
                // Append dynamic log file path based on folder
                String folder = getFolderName(port);
                String command = baseCommand + " > /home/prodaccurategems/public_html/"
                        + folder + "/logdata-" + currentDate + ".log 2>&1 &";
                String message=runCommand(command);
                statusMap.put(port, "Down - Restarting with: " +  message);
                
            }
        }
        return statusMap;
    }

    private boolean isPortOpen(String host, int port) {
        try (Socket socket = new Socket(host, port)) {
            return true;
        } catch (IOException e) {
            return false;
        }
    }
    private String runCommand(String command) {
        try {
            ProcessBuilder pb = new ProcessBuilder("bash", "-c", command);
            pb.redirectErrorStream(true);
            Process process = pb.start();

            // Don't waitFor(), because nohup background jobs exit immediately
            return "Success: Command started (nohup in background)";
        } catch (IOException e) {
            e.printStackTrace();
            return "Error: IOException - " + e.getMessage();
        }
    }

//    private String runCommand(String command) {
//        try {
//            ProcessBuilder pb = new ProcessBuilder("bash", "-c", command);
//            Process process = pb.start();
//
//            // Wait briefly to see if the process starts successfully
//            int exitCode = process.waitFor();
//            if (exitCode == 0) {
//                return "Success: Command executed";
//            } else {
//                return "Error: Command exited with code " + exitCode;
//            }
//        } catch (IOException e) {
//            e.printStackTrace();
//            return "Error: IOException - " + e.getMessage();
//        } catch (InterruptedException e) {
//            Thread.currentThread().interrupt();
//            return "Error: Interrupted while executing command";
//        }
//    }


    private String getFolderName(String port) {
        switch (port) {
            case "9000": return "Login_9000";
            case "9001": return "Category_9001";
            case "9002": return "Sub_Category_9002";
            case "9003": return "Advance_9003";
            case "9004": return "Sub_Sub_Category_9004";
            case "9005": return "PRODUCT_9005";
            case "9006": return "Shape_9006";
            //case "9007": return "ORDER_9009";
            case "9008": return "CART_9008";
            case "9009": return "ORDER_9009";
            case "9010": return "Certificate_9010";
            default: return "generic";
        }
    }
}
