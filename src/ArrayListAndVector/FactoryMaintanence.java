package ArrayListAndVector;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.ListIterator;


public class FactoryMaintanence {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		        ArrayList<String> maintenanceRecords = new ArrayList<>();
		        maintenanceRecords.add("Lathe - Gear");
		        maintenanceRecords.add("Drill - Motor");
		        maintenanceRecords.add("Lathe - Gear"); // Duplicate record allowed in ArrayList

		        // 2. Add multiple instruments / parts at once
		        ArrayList<String> newInstruments = new ArrayList<>(
		            Arrays.asList("CNC - Spindle", "Press - Valve", "Drill - Motor")
		        );
		        maintenanceRecords.addAll(newInstruments);

		        System.out.println("--- Initial Maintenance History ---");
		        displayHistory(maintenanceRecords);

		        // 3. Updating multiple parts (e.g., replacing all "Drill - Motor" entries with "Drill - Servo Motor")
		        ListIterator<String> ltr = maintenanceRecords.listIterator();
		        while (ltr.hasNext()) {
		            String record = ltr.next();
		            if (record.contains("Drill - Motor")) {
		                ltr.set("Drill - Servo Motor"); // Updates the matching part
		            }
		        }

		        System.out.println("\n--- After Updating Parts ---");
		        displayHistory(maintenanceRecords);

		        // 4. Delete (remove) a specific record (e.g., removing "Press - Valve")
		        maintenanceRecords.remove("Press - Valve"); 
		        // Or use removeIf to delete all matching records:
		        // maintenanceRecords.removeIf(rec -> rec.contains("Lathe - Gear"));

		        System.out.println("\n--- Final Maintenance History ---");
		        displayHistory(maintenanceRecords);
		    }

		    // 5. Display history of maintenance records
		    public static void displayHistory(ArrayList<String> records) {
		        for (int i = 0; i < records.size(); i++) {
		            System.out.println((i + 1) + ". " + records.get(i));
		        }
		    }
	



}
