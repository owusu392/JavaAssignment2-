public class Main {
    public static void main(String[] args) {
        // Variable declarations with data type explanations
        String fullName = "Solomon Owusu Boateng"; // String: Ideal for holding a sequence of text characters like a name.
        int age = 21; // int: Perfect for whole numbers like age where fractional values aren't needed.
        char gender = 'M'; // char: Efficient for storing a single character like 'M' or 'F'.
        double height = 1.75; // double: Used for decimal numbers requiring precision, like height in meters.
        float weight = 68.5f; // float: Suitable for single-precision decimal values like weight in kilograms.
        boolean isStudent = true; // boolean: Stores a simple true/false value, ideal for student status.
        String phoneNumber = "0247200794"; // String: Best choice here to preserve the leading zero of the phone number.
        int level = 200; // int: Appropriate for representing a specific academic year or level as a whole number.
        String programOfStudy = "HND Computer Network Management"; // String: Used to store the textual description of the academic program.

        // Displaying the information neatly
        System.out.println("=== Personal Information ===");
        System.out.println("Full Name: " + fullName);
        System.out.println("Age: " + age + " years");
        System.out.println("Gender: " + gender);
        System.out.println("Height: " + height + " m");
        System.out.println("Weight: " + weight + " kg");
        System.out.println("Is Student: " + isStudent);
        System.out.println("Phone Number: " + phoneNumber);
        System.out.println("Level: " + level);
        System.out.println("Program: " + programOfStudy);
    }
}