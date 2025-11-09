import java.util.ArrayList;

/**
 * Main class for PROG2004 A1 Assignment
 * Executes all required tasks (Parts 3 and 5) and demonstrates functionality
 */
public class AssignmentOne {

    /**
     * Main method: Entry point of the program
     * Runs Part 3 (using classes/objects) and Part 5 (appointment collection)
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        // ------------------------------ Part 3: Using classes and objects ------------------------------
        System.out.println("=== Part 3: Health Professional Objects Demonstration ===");
        // Create 3 General Practitioner objects
        GeneralPractitioner gp1 = new GeneralPractitioner(101, "Dr. Sarah Johnson", "General Practice", 18);
        GeneralPractitioner gp2 = new GeneralPractitioner(102, "Dr. Michael Lee", "General Practice", 15);
        GeneralPractitioner gp3 = new GeneralPractitioner(103, "Dr. Emily Chen", "General Practice", 20);

        // Create 2 Paediatrician objects
        Paediatrician pedia1 = new Paediatrician(201, "Dr. Lisa Wong", "Paediatrics", "0-16 years");
        Paediatrician pedia2 = new Paediatrician(202, "Dr. David Kim", "Paediatrics", "0-12 years");

        // Print details of all health professionals
        gp1.printGPDetails();
        gp2.printGPDetails();
        gp3.printGPDetails();
        pedia1.printPaediatricianDetails();
        pedia2.printPaediatricianDetails();

        // Required separator line
        System.out.println("\n------------------------------");

        // ------------------------------ Part 5: Collection of Appointments ------------------------------
        System.out.println("\n=== Part 5: Appointment Collection Demonstration ===");
        // Step 1: Declare ArrayList to store Appointment objects
        ArrayList<Appointment> appointmentList = new ArrayList<>();

        // Step 2: Create 2 GP appointments and 2 Paediatrician appointments
        createAppointment(appointmentList, "John Smith", "0412345678", "09:30", gp1);
        createAppointment(appointmentList, "Emma Davis", "0423456789", "11:15", gp2);
        createAppointment(appointmentList, "Olivia Wilson", "0434567890", "14:00", pedia1);
        createAppointment(appointmentList, "Liam Taylor", "0445678901", "16:45", pedia2);

        // Step 3: Print all existing appointments
        System.out.println("\n--- All Existing Appointments ---");
        printExistingAppointments(appointmentList);

        // Step 4: Cancel an appointment (using patient mobile: 0423456789)
        System.out.println("\n--- Canceling Appointment (Mobile: 0423456789) ---");
        cancelBooking(appointmentList, "0423456789");

        // Step 5: Print updated appointments (after cancellation)
        System.out.println("\n--- Updated Appointments After Cancellation ---");
        printExistingAppointments(appointmentList);

        // Required separator line
        System.out.println("\n------------------------------");
    }

    /**
     * Creates a new appointment and adds it to the ArrayList
     * Validates all required information before adding
     * @param appointmentList ArrayList to store the new appointment
     * @param patientName Name of the patient (cannot be empty)
     * @param patientMobile Patient's mobile number (cannot be empty)
     * @param timeSlot Preferred appointment time (format: "HH:MM")
     * @param professional Health professional for the appointment (GP/Paediatrician)
     */
    public static void createAppointment(ArrayList<Appointment> appointmentList, String patientName, String patientMobile, String timeSlot, HealthProfessional professional) {
        // Validate required fields (prevent empty/invalid data)
        if (patientName == null || patientName.trim().isEmpty()) {
            System.out.println("Error: Patient name cannot be empty. Appointment not created.");
            return;
        }
        if (patientMobile == null || patientMobile.trim().isEmpty()) {
            System.out.println("Error: Patient mobile number cannot be empty. Appointment not created.");
            return;
        }
        if (timeSlot == null || timeSlot.trim().isEmpty()) {
            System.out.println("Error: Preferred time slot cannot be empty. Appointment not created.");
            return;
        }
        if (professional == null) {
            System.out.println("Error: Health professional cannot be null. Appointment not created.");
            return;
        }

        // Create new Appointment object and add to the list
        Appointment newAppointment = new Appointment(patientName, patientMobile, timeSlot, professional);
        appointmentList.add(newAppointment);
        System.out.println("Appointment created successfully for " + patientName + " (Mobile: " + patientMobile + ")");
    }

    /**
     * Prints all appointments in the ArrayList
     * Shows a message if no appointments exist
     * @param appointmentList ArrayList containing Appointment objects
     */
    public static void printExistingAppointments(ArrayList<Appointment> appointmentList) {
        if (appointmentList.isEmpty()) {
            System.out.println("No existing appointments in the system.");
            return;
        }

        // Print each appointment's details
        for (int i = 0; i < appointmentList.size(); i++) {
            System.out.println("\nAppointment " + (i + 1) + ":");
            appointmentList.get(i).printAppointmentDetails();
        }
    }

    /**
     * Cancels an appointment by matching the patient's mobile number
     * Shows a message if no matching mobile number is found
     * @param appointmentList ArrayList containing Appointment objects
     * @param patientMobile Mobile number of the patient to cancel the appointment
     */
    public static void cancelBooking(ArrayList<Appointment> appointmentList, String patientMobile) {
        boolean isCancelled = false;

        // Iterate to find and remove the matching appointment
        for (int i = 0; i < appointmentList.size(); i++) {
            Appointment currentAppt = appointmentList.get(i);
            if (currentAppt.getPatientMobile().equals(patientMobile)) {
                appointmentList.remove(i);
                isCancelled = true;
                System.out.println("Success: Appointment for mobile number " + patientMobile + " has been canceled.");
                break; // Cancel only one appointment per mobile number
            }
        }

        // If no matching appointment found
        if (!isCancelled) {
            System.out.println("Error: No appointment found for mobile number " + patientMobile + ".");
        }
    }
}