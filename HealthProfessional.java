/**
 * Base class for all health professional types (e.g., GP, Paediatrician)
 * Implements common attributes and behaviors shared by all health professionals
 */
public class HealthProfessional {
    // Required instance variables: ID (numbers only) and name
    private int professionalId; // ID restricted to numeric values
    private String professionalName;
    
    // Additional common attribute: Specialty (e.g., "General Medicine", "Paediatrics")
    private String specialty;

    /**
     * Default constructor (no-arg)
     * Initializes attributes to default values
     */
    public HealthProfessional() {
        this.professionalId = 0;
        this.professionalName = "Unknown";
        this.specialty = "Unknown";
    }

    /**
     * Parameterized constructor
     * Initializes all instance variables of the base class
     * @param professionalId Numeric ID of the health professional
     * @param professionalName Full name of the health professional
     * @param specialty Medical specialty of the professional
     */
    public HealthProfessional(int professionalId, String professionalName, String specialty) {
        this.professionalId = professionalId;
        this.professionalName = professionalName;
        this.specialty = specialty;
    }

    /**
     * Prints all instance variables of the HealthProfessional class
     * Formats output for readability
     */
    public void printProfessionalDetails() {
        System.out.println("Health Professional ID: " + this.professionalId);
        System.out.println("Health Professional Name: " + this.professionalName);
        System.out.println("Specialty: " + this.specialty);
    }

    // Getters (required for child classes and Appointment class to access private attributes)
    public int getProfessionalId() {
        return professionalId;
    }

    public String getProfessionalName() {
        return professionalName;
    }

    public String getSpecialty() {
        return specialty;
    }
}