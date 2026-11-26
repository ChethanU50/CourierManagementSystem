
package util;

import java.io.*;
import java.util.ArrayList;
import model.Courier;

public class FileHandler {

    // File path to store courier details
    private static final String FILE_PATH = "data/couriers.txt";

    // Save courier records into file
    public static void saveCouriers(ArrayList<Courier> courierList) {

        try {
            // Create data folder if it does not exist
            File folder = new File("data");

            if (!folder.exists()) {
                folder.mkdirs();
            }

            // Write courier details into file
            BufferedWriter writer = new BufferedWriter(
                    new FileWriter(FILE_PATH));

            for (Courier courier : courierList) {

                String record = courier.getCourierId() + "," +
                        courier.getSenderName() + "," +
                        courier.getReceiverName() + "," +
                        courier.getSource() + "," +
                        courier.getDestination() + "," +
                        courier.getWeight() + "," +
                        courier.getCharges() + "," +
                        courier.getStatus();

                writer.write(record);
                writer.newLine();
            }

            writer.close();

            System.out.println("Courier records saved successfully!");

        } catch (IOException e) {

            System.out.println("Error while saving courier records!");
            e.printStackTrace();
        }
    }

    // Load courier records from file
    public static ArrayList<Courier> loadCouriers() {

        ArrayList<Courier> courierList = new ArrayList<>();

        File file = new File(FILE_PATH);

        // Check whether file exists
        if (!file.exists()) {
            return courierList;
        }

        try {
            BufferedReader reader = new BufferedReader(
                    new FileReader(FILE_PATH));

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",", -1);

                if (data.length == 8) {

                    Courier courier = new Courier(
                            Integer.parseInt(data[0]),
                            data[1],
                            data[2],
                            data[3],
                            data[4],
                            Double.parseDouble(data[5]),
                            Double.parseDouble(data[6]),
                            data[7]
                    );

                    courierList.add(courier);
                }
            }

            reader.close();

        } catch (IOException | NumberFormatException e) {

            System.out.println("Error while loading courier records!");
            e.printStackTrace();
        }

        return courierList;
    }
}
