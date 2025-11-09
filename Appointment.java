/**
 * Class to store and manage appointment data for patients
 * Links patients to specific health professionals and time slots
 */
public class Appointment {
    // Patient details (no separate Patient class required)
    private String patientName;
    private String patientMobile; // Used for canceling appointments
    
    // Appointment details
    private String preferredTimeSlot; // Format: "HH:MM" (e.g., "08:30", "14:00")
    
    // Linked health professional (polymorphic: accepts GP or Paediatrician)
    private HealthProfessional selectedProfessional;

    /**
     * Default constructor (no-arg)
     * Initializes all attributes to default values
     */
    public Appointment() {
        this.patientName = "Unknown Patient";
        this.patientMobile = "Unknown Mobile";
        this.preferredTimeSlot = "Unknown Time";
        this.selectedProfessional = new HealthProfessional();
    }

    /**
     * Parameterized constructor
     * Initializes all instance variables (validates non-null values)
     * @param patientName Name of the patient (cannot be empty)
     * @param patientMobile Patient's mobile number (cannot be empty)
     * @param preferredTimeSlot Desired appointment time (format: "HH:MM")
     * @param selectedProfessional Health professional for the appointment (GP/Paediatrician)
     */
    public Appointment(String patientName, String patientMobile, String preferredTimeSlot, HealthProfessional selectedProfessional) {
        // Basic validation (prevent empty values)
        this.patientName = (patientName != null && !patientName.trim().isEmpty()) ? patientName : "Unknown Patient";
        this.patientMobile = (patientMobile != null && !patientMobile.trim().isEmpty()) ? patientMobile : "Unknown Mobile";
        this.preferredTimeSlot = (preferredTimeSlot != null && !preferredTimeSlot.trim().isEmpty()) ? preferredTimeSlot : "Unknown Time";
        this.selectedProfessional = (selectedProfessional != null) ? selectedProfessional : new HealthProfessional();
    }

    /**
     * Prints all appointment details
     * Includes patient info, time slot, and linked health professional details
     */
    public void printAppointmentDetails() {
        System.out.println("\n--- Appointment Details ---");
        System.out.println("Patient Name: " + this.patientName);
        System.out.println("Patient Mobile: " + this.patientMobile);
        System.out.println("Preferred Time Slot: " + this.preferredTimeSlot);
        System.out.println("Linked Health Professional:");
        // Print professional details (polymorphic behavior)
        if (selectedProfessional instanceof GeneralPractitioner) {
            ((GeneralPractitioner) selectedProfessional).printGPDetails();
        } else if (selectedProfessional instanceof Paediatrician) {
            ((Paediatrician) selectedProfessional).printPaediatricianDetails();
        } else {
            selectedProfessional.printProfessionalDetails();
        }
        System.out.println("---------------------------");
    }

    // Getter for patientMobile (required for canceling appointments)
    public String getPatientMobile() {
        return patientMobile;
    }

    // Getter for selectedProfessional (for verification)
    public HealthProfessional getSelectedProfessional() {
        return selectedProfessional;
    }
}