/**
 * Child class of HealthProfessional, represents a General Practitioner (GP)
 * Adds unique attributes and behaviors specific to GPs
 */
public class GeneralPractitioner extends HealthProfessional {
    // Unique attribute: Maximum number of patients a GP can see per day
    private int maxDailyPatients;

    /**
     * Default constructor (no-arg)
     * Calls base class default constructor and initializes unique attribute
     */
    public GeneralPractitioner() {
        super(); // Inherit base class default values
        this.maxDailyPatients = 15; // Default max patients for GPs
    }

    /**
     * Parameterized constructor
     * Initializes all base class attributes and unique child class attribute
     * @param professionalId Numeric ID (inherited from base class)
     * @param professionalName Name (inherited from base class)
     * @param specialty Specialty (inherited from base class, default "General Practice")
     * @param maxDailyPatients Max patients the GP can see per day (unique)
     */
    public GeneralPractitioner(int professionalId, String professionalName, String specialty, int maxDailyPatients) {
        super(professionalId, professionalName, specialty); // Call base class parameterized constructor
        this.maxDailyPatients = maxDailyPatients;
    }

    /**
     * Prints full details of the General Practitioner
     * Includes both inherited attributes (from base class) and unique attributes
     */
    public void printGPDetails() {
        System.out.println("\n=== Health Professional Type: General Practitioner ===");
        super.printProfessionalDetails(); // Call base class method to print inherited attributes
        System.out.println("Maximum Daily Patients: " + this.maxDailyPatients);
    }

    // Getter for unique attribute (used in Appointment class)
    public int getMaxDailyPatients() {
        return maxDailyPatients;
    }
}