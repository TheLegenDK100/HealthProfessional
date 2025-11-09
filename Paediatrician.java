/**
 * Child class of HealthProfessional, represents a Paediatrician (child doctor)
 * Adds unique attributes and behaviors specific to paediatricians
 */
public class Paediatrician extends HealthProfessional {
    // Unique attribute: Age range of patients the paediatrician treats (e.g., "0-18 years")
    private String patientAgeRange;

    /**
     * Default constructor (no-arg)
     * Calls base class default constructor and initializes unique attribute
     */
    public Paediatrician() {
        super(); // Inherit base class default values
        this.patientAgeRange = "0-18 years"; // Default age range for paediatricians
    }

    /**
     * Parameterized constructor
     * Initializes all base class attributes and unique child class attribute
     * @param professionalId Numeric ID (inherited from base class)
     * @param professionalName Name (inherited from base class)
     * @param specialty Specialty (inherited from base class, default "Paediatrics")
     * @param patientAgeRange Age range of patients (unique)
     */
    public Paediatrician(int professionalId, String professionalName, String specialty, String patientAgeRange) {
        super(professionalId, professionalName, specialty); // Call base class parameterized constructor
        this.patientAgeRange = patientAgeRange;
    }

    /**
     * Prints full details of the Paediatrician
     * Includes both inherited attributes (from base class) and unique attributes
     */
    public void printPaediatricianDetails() {
        System.out.println("\n=== Health Professional Type: Paediatrician ===");
        super.printProfessionalDetails(); // Call base class method to print inherited attributes
        System.out.println("Patient Age Range: " + this.patientAgeRange);
    }

    // Getter for unique attribute (used in Appointment class)
    public String getPatientAgeRange() {
        return patientAgeRange;
    }
}