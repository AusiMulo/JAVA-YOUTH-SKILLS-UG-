import java.util.Scanner;

/** Scanner-driven, controlled menu with validation and clean termination (Part d). */
public class Main {
    public static void main(String[] args) {
        YouthRegistryManager registry = new YouthRegistryManager();
        System.out.println("YOUTHSKILZ UGANDA REGISTRY");
        System.out.println("Academic demo | records are kept in memory for this session.");
        // Try-with-resources closes Scanner on normal exit and unexpected failures.
        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                printMenu();
                try {
                    int choice = readInt(scanner, "Choose an option: ", 1, 5);
                    switch (choice) {
                        case 1: registerParticipant(scanner, registry); break;
                        case 2: registry.listAll(); break;
                        case 3:
                            registry.displayLookup(readText(scanner, "National ID: "));
                            break;
                        case 4: updateGrant(scanner, registry); break;
                        case 5: running = false; break;
                        default: System.out.println("Choose an option from 1 to 5.");
                    }
                } catch (EndOfInputException ex) {
                    System.out.println("\nInput ended; closing the registry.");
                    running = false;
                } catch (IllegalArgumentException ex) {
                    System.out.println("Unable to complete request: " + ex.getMessage());
                }
            }
        }
        System.out.println("Thank you for using YouthSkilz. Goodbye!");
    }

    private static void printMenu() {
        System.out.println("\n1. Register new participant");
        System.out.println("2. List all records");
        System.out.println("3. Lookup participant by ID");
        System.out.println("4. Evaluate/update grant status");
        System.out.println("5. Exit");
    }

    private static void registerParticipant(Scanner scanner, YouthRegistryManager registry) {
        String id = readText(scanner, "National ID: ");
        if (registry.findByNationalId(id) != null) {
            System.out.println("A participant with that ID already exists.");
            return;
        }
        String name = readText(scanner, "Full name: ");
        int age = readInt(scanner, "Age (1-120): ", 1, 120);
        String district = readText(scanner, "District: ");
        System.out.println("Skill tracks: 1. Digital Skills  2. Tailoring  3. Agribusiness");
        int trackChoice = readInt(scanner, "Choose skill track (1-3): ", 1, 3);
        String track = switch (trackChoice) {
            case 1 -> "Digital Skills";
            case 2 -> "Tailoring";
            default -> "Agribusiness";
        };
        double attendance = readAttendance(scanner);
        YouthParticipant participant = new YouthParticipant(id, name, age, district, track, attendance);
        registry.register(participant);
        System.out.println("Participant registered successfully.\n" + participant);
    }

    private static void updateGrant(Scanner scanner, YouthRegistryManager registry) {
        String id = readText(scanner, "National ID: ");
        if (registry.findByNationalId(id) == null) {
            System.out.println("No participant found for that national ID.");
            return;
        }
        double attendance = readAttendance(scanner);
        registry.updateAttendanceAndEvaluate(id, attendance);
        System.out.println("Grant status updated.");
        registry.displayLookup(id);
    }

    private static String readText(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (!scanner.hasNextLine()) {
                throw new EndOfInputException();
            }
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("Input must not be empty. Please try again.");
        }
    }

    private static int readInt(Scanner scanner, String prompt, int min, int max) {
        while (true) {
            String input = readText(scanner, prompt);
            try {
                int value = Integer.parseInt(input);
                if (value >= min && value <= max) {
                    return value;
                }
            } catch (NumberFormatException ex) {
                // Invalid text returns to the same prompt instead of crashing.
            }
            System.out.printf("Enter a whole number from %d to %d.%n", min, max);
        }
    }

    private static double readAttendance(Scanner scanner) {
        while (true) {
            String input = readText(scanner, "Attendance percentage (0-100): ");
            try {
                double value = Double.parseDouble(input);
                if (Double.isFinite(value) && value >= 0 && value <= 100) {
                    return value;
                }
            } catch (NumberFormatException ex) {
                // The next iteration reads a fresh complete line.
            }
            System.out.println("Enter a finite attendance percentage from 0 to 100.");
        }
    }

    private static class EndOfInputException extends RuntimeException {
        private static final long serialVersionUID = 1L;
    }
}
