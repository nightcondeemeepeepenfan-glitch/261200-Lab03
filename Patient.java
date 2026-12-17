//ศิริกัลยา ขัติเรือง 680610793
public class Patient {
    private int id, birthYear;                    // patient's ID, year of birth (CE)
    private String name, bloodGroup, phoneNumber; // full name, blood group, phone (XXX-XXX-XXXX)
    private double height, weight;                // height (cm), weight (kg)

    // Main constructor: all validation is done here
    public Patient(int id, String name, int birthYear, double height, double weight,
                   String bloodGroup, String phoneNumber) {
        this.id = id;

        if (name != null && !name.trim().isEmpty())
            this.name = name;
        else
            this.name = "Unknown";

        if (birthYear >= 1900 && birthYear <= 2026) // this year is 2026
            this.birthYear = birthYear;
        else
            this.birthYear = 2000; // default birth year

        if (height >= 30 && height <= 300)   // valid range: 30-300 cm
            this.height = height;
        else
            this.height = 160;               // default height

        if (weight >= 0.5 && weight <= 500)  // valid range: 0.5-500 kg
            this.weight = weight;
        else
            this.weight = 60;                // default weight

        if (bloodGroup != null && bloodGroup.matches("(A|B|AB|O)[+-]?"))
            this.bloodGroup = bloodGroup;
        else
            this.bloodGroup = "Unknown";

        if (phoneNumber != null && phoneNumber.matches("\\d{3}-\\d{3}-\\d{4}"))
            this.phoneNumber = phoneNumber;
        else
            this.phoneNumber = "Unknown";
    }

    // Constructor without blood group and phone number
    public Patient(int id, String name, int birthYear, double height, double weight) {
        this(id, name, birthYear, height, weight, "Unknown", "Unknown");
    }

    // Default constructor
    public Patient() {
        this(999, "Unknown", 2026, 160, 60);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getBirthYear() {
        return birthYear;
    }

    public double getHeight() {
        return height;
    }

    public double getWeight() {
        return weight;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    // Returns -1 if currentYear is invalid
    public int getAge(int currentYear) {
        if (currentYear > 2000 && currentYear >= birthYear)
            return currentYear - birthYear;
        return -1;
    }

    // BMI = weight (kg) / height (m)^2
    public double getBMI() {
        double heightInMeters = height / 100;
        return weight / (heightInMeters * heightInMeters);
    }

    public String getDetails(int currentYear) {
        return "Patient Name: " + name + "\n" +
                "Patient Age: " + getAge(currentYear) + "\n" +
                "Patient Height (cm): " + height + "\n" +
                "Patient Weight (kg): " + weight + "\n" +
                "Patient Blood Group: " + bloodGroup + "\n" +
                "Patient Phone Number: " + phoneNumber;
    }
}