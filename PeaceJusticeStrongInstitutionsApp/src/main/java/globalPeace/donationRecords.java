/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package globalPeace;
import java.io.FileWriter;
import java.io.File;
import java.util.Scanner;

public class donationRecords {
    private static final String FILE_NAME = "donationRecords.txt";

    public static void saveDonation(String name, String dob, int amount) {

        try {
            FileWriter writer = new FileWriter(FILE_NAME, true);

            writer.write("name:\"" + name + "\" "
                    + "dob:\"" + dob + "\" "
                    + "donation amount:\"" + amount + "$\"\n");

            writer.close();

        } catch (Exception e) {
            System.out.println("Error saving donation.");
        }
    }

    public static String getAllDonations() {

        String records = "";
    int total = 0;

    try {
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return "No donations recorded yet.\n\nTotal: $0";
        }

        Scanner scanner = new Scanner(file);

        while (scanner.hasNextLine()) {

            String line = scanner.nextLine();

            String[] details = line.split("\"");

            String name = details[1];
            int amount = Integer.parseInt(details[5].replace("$", ""));

            total = total + amount;

            records = records + "Name: " + name
                    + "     Donation: " + amount + "$\n";
        }

        scanner.close();

    } catch (Exception e) {
        return "Error reading donation records.";
    }

    if (records.isEmpty()) {
        return "No donations recorded yet.\n\nTotal: $0";
    }

    records = records + "\n-------------------------\n";
    records = records + "TOTAL DONATIONS: $" + total;

    return records;
}
}
