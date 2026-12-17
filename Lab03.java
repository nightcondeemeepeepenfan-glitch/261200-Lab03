//ศิริกัลยา ขัติเรือง 680610793
public class Lab03 {
    public static void main(String[] args) {
        int currentYear = 2026;

        // Test valid patient
        Patient validPatient = new Patient(1001, "John Doe", 1978, 175.5, 78.0, "A", "123-456-7890");
        System.out.println(validPatient.getDetails(currentYear));
        System.out.printf("Patient BMI: %.2f%n%n", validPatient.getBMI());

        // Test invalid values (defaults should be used)
        Patient invalidPatient = new Patient(1002, "Joe Dohn", 1990, -160.0, -65.0, "X", "12345");
        System.out.println(invalidPatient.getDetails(currentYear));
        System.out.printf("Patient BMI: %.2f%n%n", invalidPatient.getBMI());

        // Test default constructor
        Patient defaultPatient = new Patient();
        System.out.println(defaultPatient.getDetails(currentYear));
        System.out.printf("Patient BMI: %.2f%n%n", defaultPatient.getBMI());

        // Test invalid current year (age should be -1)
        System.out.println("Age in year 1026: " + validPatient.getAge(1026));
    }
}