import java.util.Scanner;
import java.util.Random;

public class HealthKiosk {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    Random rand = new Random();

    double metricValue = 0;
    int roundedBmi = 0;
    String service = "";
    
    // Task 0: == Welcome line ==
    System.out.println("\n=== Welcome to Ashesi Health Kiosk ===");
    
    // Task 1: == Service Router ==
    System.out.println("Enter your service code (P/L/T/C): ");
    String letter = input.next();
    char code = letter.charAt(0);
    code = Character.toUpperCase(code);

    switch (code) {
      case 'P' :
        System.out.println("Go to: Pharmacy Desk");
        service = "PHARMACY";
        break;
      case 'L' :
        System.out.println("Go to: Lab Desk");
        service = "LAB";
        break;
      case 'T' :
        System.out.println("Go to: Triege Desk");
        service = "TRIAGE";
        break;
      case 'C' :
        System.out.println("Go to: Counselling Desk"); 
        service = "COUNSELLING";
        break;
      default :
        System.out.println("This service code does not exist");
    }

    // Task 2: == Mini Health Metric ==
    System.out.println("\n Choose Health Metric: ");
    System.out.println("1. BMI");
    System.out.println("2. Dosage round-up");
    System.out.println("3. Trig Helper");
    System.out.println("Enter your choice(1-3): ");
    int choice = input.nextInt();
    
    switch (choice) {
      case 1:
        System.out.print("Enter your weight(in kg): ");
        double weight = input.nextDouble();
        System.out.print("Enter your height(in m): ");
        double height = input.nextDouble();
        double bmi = weight / (height * height);
        bmi = Math.round(bmi * 10) / 10.0;
        metricValue = bmi;
        roundedBmi = (int)Math.round(bmi);

        System.out.print("BMI: " + bmi + " Category: ");
        if (bmi < 18.5) {
          System.out.println("Underweight");
        } else if (bmi < 25.0) {
          System.out.println("Normal");
        } else if (bmi < 30.0) {
          System.out.println("Overweight");
        } else {
          System.out.println("Obese");
        }
        break;

      case 2:
        System.out.println("Enter required dosage(in mg): ");
        double dosage = input.nextDouble();
        int tablets = (int) Math.ceil(dosage / 250.0);
        metricValue = tablets;
        roundedBmi = tablets;
        System.out.print("Number of tablets: " + tablets);
        break;

      case 3:
        System.out.println("Enter angle(in degrees): ");
        double angle = input.nextDouble();
        double radian = Math.toRadians(angle);
        double sine = Math.round(Math.sin(radian) * 1000) / 1000.0;
        double cosine = Math.round(Math.cos(radian) * 1000) / 1000.0;
        metricValue = sine;
        roundedBmi = (int)Math.round(sine * 100);
        System.out.println("sin(" + angle + ") = " + sine);
        System.out.println("cos(" + angle + ") = " + cosine);
        break;

      default:
        System.out.println("Your health metric choice is invalid");
        break;

    // Task 3: == ID Sanity Check ==
    char randomCharacter = (char)('A' + rand.nextInt(26));
    String id = "" + randomCharacter;
    int digit1 = "" + rand.nextInt(7);
    int digit2 = 3 + rand.nextInt(7);
    int digit3 = 3 + rand.nextInt(7);
    int digit4 = 3 + rand.nextInt(7);
    id += digit1;
    id += digit2;
    id += digit3;
    id += digit4;

    System.out.println("Generated ID: " + id);
    if (id.length() != 5) {
      System.out.println("Id length too short!!");
    } else if (!Character.isLetter(id.charAt(0))) {
      System.out.println("Id invalid!, first character must be a letter.")
    } else {
    boolean isDigits = true;
    if (!Character.isDigit(id.charAt(1))) isDigits = false
    if (!Character.isDigit(id.charAt(2))) isDigits = false
    if (!Character.isDigit(id.charAt(3))) isDigits = false
    if (!Character.isDigit(id.charAt(4))) isDigits = false

    
    if (!isDigits) {
      System.out.println("Id invalid!! The last 4 must be ")
    } else {
      System.out.println("Id is perfectly fine");
    } 

    // Task 4: == Secure Display Code ==
    System.out.println("Enter your first name: ");
    String name = input.nextLine();
    char firstName = name.charAt(0);
    firstName = Character.toUpperCase(firstName);
    char shifted = (char)('A' + (firstName - 'A' + 2) % 26);
    String finalTwo = id.substring(3,5);
    String displayCode = shifted + finalTwo + " " + roundedBmi;
    System.out.println("Display Code : " + displayCode);

    // Task 5: == Service Summary ==
    System.out.println("Summary: " + service + " | ID = " + id + " | ");
    if (service.equals("TRIAGE")) {
      System.out.println("BMI = " + metricValue + " | ");
    }
    System.out.println("Code = " + displayCode);
    System.out.println("\n=== Thank you for using Ashesi Health Kiosk ===");
  }
    input.close();
  }