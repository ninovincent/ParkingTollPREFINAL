package Main;

import Config.config;
import java.util.Scanner;
import java.util.List;
import java.util.Map;


public class Main {
    
    private static config dbConfig;
    

    private static final String APPROVED_STATUS = "Approved";
    private static final String PENDING_STATUS = "Pending";
    private static final String COMPLETED_STATUS = "Completed";
    

    public static void main(String[] args) {

        dbConfig = new config();
        config.initializeSchema();
        
        Scanner sc = new Scanner(System.in);
        
        dbConfig.println("=== PARKING TOLL SYSTEM ===");
        dbConfig.println("Welcome to the Parking Management System!");
        
        do {
            dbConfig.println("\n=== MAIN MENU ===");
            dbConfig.println("1. Login");
            dbConfig.println("2. Register");
            dbConfig.println("3. Exit");
            dbConfig.print("Enter your choice (1-3): ");
            
            try {
                int choice = sc.nextInt();
                
                switch (choice) {
                    case 1:
                        Map<String, Object> loggedInUser = loginUser(sc);
                        if (loggedInUser != null) {
                            userDashboard(loggedInUser, sc);
                        }
                        break;
                    case 2:
                        registerUser(sc);
                        break;
                    case 3:
                        dbConfig.println("Thank you for using Parking Toll System!");
                        sc.close();
                        return;
                    default:
                        dbConfig.println("Invalid choice. Please select 1-3.");
                }
            } catch (Exception e) {
                dbConfig.println("Invalid input. Please enter a number between 1-3.");
                sc.nextLine(); 
            }
            
            dbConfig.print("Do you want to continue? (Y/N): ");
            char cont = sc.next().charAt(0);
            if (cont != 'Y' && cont != 'y') break;
            
        } while (true);
        
        sc.close();
    }
    

    private static Map<String, Object> loginUser(Scanner sc) {
        dbConfig.println("=== USER LOGIN ===");
        sc.nextLine(); 
        
        dbConfig.print("Enter user number: ");
        String userNumber = sc.nextLine().trim();
        
        dbConfig.print("Enter password: ");
        String password = sc.nextLine().trim();
        
        String sql = "SELECT * FROM tbl_user WHERE u_number = ? AND u_pass = ?";
        List<Map<String, Object>> results = dbConfig.fetchRecords(sql, userNumber, password);
        
        if (!results.isEmpty()) {
            Map<String, Object> user = results.get(0);
            dbConfig.println("Login successful!");
            dbConfig.println("Welcome, " + user.get("complete_name") + "!");
            dbConfig.println("User Type: " + user.get("u_type"));
            dbConfig.println("Status: " + user.get("u_status"));
            return user;
        } else {
            dbConfig.println("Login failed! Invalid credentials.");
            return null;
        }
    }
    

    private static void registerUser(Scanner sc) {
        dbConfig.println("=== USER REGISTRATION ===");
        sc.nextLine(); 
        
        dbConfig.print("Enter complete name: ");
        String completeName = sc.nextLine().trim();
        
        dbConfig.print("Enter email: ");
        String email = sc.nextLine().trim();
        
        dbConfig.print("Enter user type (Driver/Operator/Admin): ");
        String userType = sc.nextLine().trim();
        
        dbConfig.print("Enter user number: ");
        String userNumber = sc.nextLine().trim();
        
        dbConfig.print("Enter license plate: ");
        String licensePlate = sc.nextLine().trim();
        
        dbConfig.print("Enter address: ");
        String address = sc.nextLine().trim();
        
        dbConfig.print("Enter password: ");
        String password = sc.nextLine().trim();
        
        String sql = "INSERT INTO tbl_user (complete_name, u_email, u_type, u_status, u_pass, u_number, license_plate, u_address) VALUES (?,?,?,?,?,?,?,?)";
        dbConfig.addRecord(sql, completeName, email, userType, PENDING_STATUS, password, userNumber, licensePlate, address);
    }
    

    private static void userDashboard(Map<String, Object> user, Scanner sc) {
        String userType = user.get("u_type").toString();
        String userName = user.get("complete_name").toString();
        
        do {
            dbConfig.println("\n=== DASHBOARD - Welcome " + userName + " ===");
            dbConfig.println("User Type: " + userType);
            
            if ("Admin".equals(userType)) {
                adminDashboard(sc);
            } else if ("Operator".equals(userType)) {
                operatorDashboard(sc);
            } else {
                driverDashboard(sc);
            }
            
            dbConfig.print("Do you want to continue in dashboard? (Y/N): ");
            char cont = sc.next().charAt(0);
            if (cont != 'Y' && cont != 'y') break;
            
        } while (true);
    }
    

    private static void adminDashboard(Scanner sc) {
        dbConfig.println("\n=== ADMIN DASHBOARD ===");
        dbConfig.println("1. User Management");
        dbConfig.println("2. Car Management");
        dbConfig.println("3. Payment Management");
        dbConfig.println("4. Toll Information Management");
        dbConfig.println("5. View All Data");
        dbConfig.println("6. Logout");
        dbConfig.print("Enter your choice (1-6): ");
        
        try {
            int choice = sc.nextInt();
            
            switch (choice) {
                case 1:
                    userManagement(sc);
                    break;
                case 2:
                    carManagement(sc);
                    break;
                case 3:
                    paymentManagement(sc);
                    break;
                case 4:
                    tollInformationManagement(sc);
                    break;
                case 5:
                    viewAllData();
                    break;
                case 6:
                    dbConfig.println("Logged out successfully!");
                    return;
                default:
                    dbConfig.println("Invalid choice. Please select 1-6.");
            }
        } catch (Exception e) {
            dbConfig.println("Invalid input. Please enter a number between 1-6.");
            sc.nextLine();
        }
    }
    

    private static void operatorDashboard(Scanner sc) {
        dbConfig.println("\n=== OPERATOR DASHBOARD ===");
        dbConfig.println("1. View Users");
        dbConfig.println("2. View Cars");
        dbConfig.println("3. Payment Management");
        dbConfig.println("4. Toll Information Management");
        dbConfig.println("5. Logout");
        dbConfig.print("Enter your choice (1-5): ");
        
        try {
            int choice = sc.nextInt();
            
            switch (choice) {
                case 1:
                    viewAllUsers();
                    break;
                case 2:
                    viewAllCars();
                    break;
                case 3:
                    paymentManagement(sc);
                    break;
                case 4:
                    tollInformationManagement(sc);
                    break;
                case 5:
                    dbConfig.println("Logged out successfully!");
                    return;
                default:
                    dbConfig.println("Invalid choice. Please select 1-5.");
            }
        } catch (Exception e) {
            dbConfig.println("Invalid input. Please enter a number between 1-5.");
            sc.nextLine(); 
        }
    }
    

    private static void driverDashboard(Scanner sc) {
        dbConfig.println("\n=== DRIVER DASHBOARD ===");
        dbConfig.println("1. View My Profile");
        dbConfig.println("2. View My Cars");
        dbConfig.println("3. View My Payments");
        dbConfig.println("4. View My Toll Sessions");
        dbConfig.println("5. Logout");
        dbConfig.print("Enter your choice (1-5): ");
        
        try {
            int choice = sc.nextInt();
            
            switch (choice) {
                case 1:
                    dbConfig.println("Profile viewing functionality would be implemented here");
                    break;
                case 2:
                    dbConfig.println("My cars viewing functionality would be implemented here");
                    break;
                case 3:
                    dbConfig.println("My payments viewing functionality would be implemented here");
                    break;
                case 4:
                    dbConfig.println("My toll sessions viewing functionality would be implemented here");
                    break;
                case 5:
                    dbConfig.println("Logged out successfully!");
                    return;
                default:
                    dbConfig.println("Invalid choice. Please select 1-5.");
            }
        } catch (Exception e) {
            dbConfig.println("Invalid input. Please enter a number between 1-5.");
            sc.nextLine();
        }
    }
    

    private static void userManagement(Scanner sc) {
        do {
            dbConfig.println("\n=== USER MANAGEMENT ===");
            dbConfig.println("1. View All Users");
            dbConfig.println("2. Add New User");
            dbConfig.println("3. Back to Dashboard");
            dbConfig.print("Enter your choice (1-3): ");
            
            try {
                int choice = sc.nextInt();
                
                switch (choice) {
                    case 1:
                        viewAllUsers();
                        break;
                    case 2:
                        addNewUser(sc);
                        break;
                    case 3:
                        return;
                    default:
                        dbConfig.println("Invalid choice. Please select 1-3.");
                }
            } catch (Exception e) {
                dbConfig.println("Invalid input. Please enter a number between 1-3.");
                sc.nextLine(); 
            }
            
            dbConfig.print("Continue with User Management? (Y/N): ");
            char cont = sc.next().charAt(0);
            if (cont != 'Y' && cont != 'y') break;
            
        } while (true);
    }
    

    private static void carManagement(Scanner sc) {
        do {
            dbConfig.println("\n=== CAR MANAGEMENT ===");
            dbConfig.println("1. View All Cars");
            dbConfig.println("2. Add New Car");
            dbConfig.println("3. Back to Dashboard");
            dbConfig.print("Enter your choice (1-3): ");
            
            try {
                int choice = sc.nextInt();
                
                switch (choice) {
                    case 1:
                        viewAllCars();
                        break;
                    case 2:
                        addNewCar(sc);
                        break;
                    case 3:
                        return;
                    default:
                        dbConfig.println("Invalid choice. Please select 1-3.");
                }
            } catch (Exception e) {
                dbConfig.println("Invalid input. Please enter a number between 1-3.");
                sc.nextLine();
            }
            
            dbConfig.print("Continue with Car Management? (Y/N): ");
            char cont = sc.next().charAt(0);
            if (cont != 'Y' && cont != 'y') break;
            
        } while (true);
    }
    

    @SuppressWarnings("empty-statement")
    private static void paymentManagement(Scanner sc) {
        do {
            dbConfig.println("\n=== PAYMENT MANAGEMENT ===");
            dbConfig.println("1. View All Payments");
            dbConfig.println("2. Add New Payment");
            dbConfig.println("3. Back to Dashboard");
            dbConfig.print("Enter your choice (1-3): ");
            
            try {
                int choice = sc.nextInt();
                
                switch (choice) {
                    case 1:
                        viewAllPayments();
                        break;
                    case 2:
                        addNewPayment(sc);
                        break;
                    case 3:
                        return;
                    default:
                        dbConfig.println("Invalid choice. Please select 1-3.");
                }
            } catch (Exception e) {
                dbConfig.println("Invalid input. Please enter a number between 1-3.");
                sc.nextLine(); 
            
            dbConfig.print("Continue with Payment Management? (Y/N): ");
            char cont = sc.next().charAt(0);
            if (cont != 'Y' && cont != 'y') break;
            
        } while (true);

    

    private static void tollInformationManagement(Scanner sc) {
        do {
            dbConfig.println("\n=== TOLL INFORMATION MANAGEMENT ===");
            dbConfig.println("1. View All Toll Sessions");
            dbConfig.println("2. Add New Toll Session");
            dbConfig.println("3. Update Toll Session (Exit)");
            dbConfig.println("4. View Toll Sessions by Status");
            dbConfig.println("5. View Toll Sessions by Car ID");
            dbConfig.println("6. Delete Toll Session");
            dbConfig.println("7. Back to Dashboard");
            dbConfig.print("Enter your choice (1-7): ");
            
            try {
                int choice = sc.nextInt();
                
                switch (choice) {
                    case 1:
                        viewAllTollSessions();
                        break;
                    case 2:
                        addNewTollSession(sc);
                        break;
                    case 3:
                        updateTollSession(sc);
                        break;
                    case 4:
                        viewTollSessionsByStatus(sc);
                        break;
                    case 5:
                        viewTollSessionsByCarId(sc);
                        break;
                    case 6:
                        deleteTollSession(sc);
                        break;
                    case 7:
                        return;
                    default:
                        dbConfig.println("Invalid choice. Please select 1-7.");
                }
            } catch (Exception e) {
                dbConfig.println("Invalid input. Please enter a number between 1-7.");
                sc.nextLine(); 
            }
            
            dbConfig.print("Continue with Toll Information Management? (Y/N): ");
            char cont = sc.next().charAt(0);
            if (cont != 'Y' && cont != 'y') break;
            
        } while (true);
    }
    

    private static void viewAllData() {
        dbConfig.println("=== ALL SYSTEM DATA ===");
        
        dbConfig.println("\n--- USERS ---");
        viewAllUsers();
        
        dbConfig.println("\n--- CARS ---");
        viewAllCars();
        
        dbConfig.println("\n--- PAYMENTS ---");
        viewAllPayments();
        
        dbConfig.println("\n--- TOLL SESSIONS ---");
        viewAllTollSessions();
    }
    

    private static void viewAllUsers() {
        dbConfig.println("=== ALL USERS ===");
        String sql = "SELECT u_id, complete_name, u_email, u_type, u_status, u_number, license_plate, u_address, created_date FROM tbl_user ORDER BY u_id";
        String[] headers = {"ID", "Name", "Email", "Type", "Status", "Number", "License", "Address", "Created"};
        String[] columns = {"u_id", "complete_name", "u_email", "u_type", "u_status", "u_number", "license_plate", "u_address", "created_date"};
        dbConfig.viewRecords(sql, headers, columns);
    }
    

    private static void addNewUser(Scanner sc) {
        dbConfig.println("=== ADD NEW USER ===");
        sc.nextLine(); 
        
        dbConfig.print("Enter complete name: ");
        String completeName = sc.nextLine().trim();
        
        dbConfig.print("Enter email: ");
        String email = sc.nextLine().trim();
        
        dbConfig.print("Enter user type: ");
        String userType = sc.nextLine().trim();
        
        dbConfig.print("Enter user number: ");
        String userNumber = sc.nextLine().trim();
        
        dbConfig.print("Enter license plate: ");
        String licensePlate = sc.nextLine().trim();
        
        dbConfig.print("Enter address: ");
        String address = sc.nextLine().trim();
        
        dbConfig.print("Enter password: ");
        String password = sc.nextLine().trim();
        
        dbConfig.print("Enter status (Pending/Approved/Suspended): ");
        String status = sc.nextLine().trim();
        
        
        String sql = "INSERT INTO tbl_user (complete_name, u_email, u_type, u_status, u_pass, u_number, license_plate, u_address) VALUES (?,?,?,?,?,?,?,?)";
        dbConfig.addRecord(sql, completeName, email, userType, status, password, userNumber, licensePlate, address);
    }
    

    private static void viewAllCars() {
        dbConfig.println("=== ALL CARS ===");
        String sql = "SELECT car_id, license_plate, user_id, vehicle_model, vehicle_color, registered_date FROM tbl_car ORDER BY car_id";
        String[] headers = {"Car ID", "License Plate", "User ID", "Model", "Color", "Registered"};
        String[] columns = {"car_id", "license_plate", "user_id", "vehicle_model", "vehicle_color", "registered_date"};
        dbConfig.viewRecords(sql, headers, columns);
    }
    

    private static void addNewCar(Scanner sc) {
        dbConfig.println("=== ADD NEW CAR ===");
        sc.nextLine(); 
        
        dbConfig.print("Enter car ID: ");
        String carId = sc.nextLine().trim();
        
        dbConfig.print("Enter license plate: ");
        String licensePlate = sc.nextLine().trim();
        
        dbConfig.print("Enter user ID: ");
        String userId = sc.nextLine().trim();
        
        dbConfig.print("Enter vehicle model: ");
        String vehicleModel = sc.nextLine().trim();
        
        dbConfig.print("Enter vehicle color: ");
        String vehicleColor = sc.nextLine().trim();
        

        String sql = "INSERT INTO tbl_car (car_id, license_plate, user_id, vehicle_model, vehicle_color) VALUES (?,?,?,?,?)";
        dbConfig.addRecord(sql, carId, licensePlate, userId, vehicleModel, vehicleColor);
    }
    

    private static void viewAllPayments() {
        dbConfig.println("=== ALL PAYMENTS ===");
        String sql = "SELECT payment_id, user_id, session_id, amount_paid, payment_time, payment_method, transaction_status FROM tbl_payments ORDER BY payment_id";
        String[] headers = {"Payment ID", "User ID", "Session ID", "Amount", "Time", "Method", "Status"};
        String[] columns = {"payment_id", "user_id", "session_id", "amount_paid", "payment_time", "payment_method", "transaction_status"};
        dbConfig.viewRecords(sql, headers, columns);
    }
    

    private static void addNewPayment(Scanner sc) {
        dbConfig.println("=== ADD NEW PAYMENT ===");
        sc.nextLine(); 
        
        dbConfig.print("Enter user ID: ");
        int userId = sc.nextInt();
        
        dbConfig.print("Enter session ID: ");
        int sessionId = sc.nextInt();
        
        dbConfig.print("Enter amount paid: ");
        double amountPaid = sc.nextDouble();
        
        sc.nextLine(); 
        dbConfig.print("Enter payment time: ");
        String paymentTime = sc.nextLine().trim();
        
        dbConfig.print("Enter payment method (Cash/Card/Digital/Mobile): ");
        String paymentMethod = sc.nextLine().trim();
        
        dbConfig.print("Enter transaction status (Pending/Completed/Failed/Refunded): ");
        String transactionStatus = sc.nextLine().trim();
        

        String sql = "INSERT INTO tbl_payments (user_id, session_id, amount_paid, payment_time, payment_method, transaction_status) VALUES (?,?,?,?,?,?)";
        dbConfig.addRecord(sql, userId, sessionId, amountPaid, paymentTime, paymentMethod, transactionStatus);
    }
    
    private static void viewAllTollSessions() {
        dbConfig.println("=== ALL TOLL SESSIONS ===");
        dbConfig.viewAllTollSessions();
    }
    
    private static void addNewTollSession(Scanner sc) {
        dbConfig.println("=== ADD NEW TOLL SESSION ===");
        sc.nextLine(); 
                
        
        dbConfig.print("Enter car ID: ");
        int carId = sc.nextInt();
        
        sc.nextLine(); 
        dbConfig.print("Enter spot ID: ");
        String spotId = sc.nextLine().trim();
        
        dbConfig.print("Enter entry time (as integer): ");
        int entryTime = sc.nextInt();
        
        sc.nextLine(); 
        dbConfig.print("Enter toll rate applied: ");
        String tollRateApplied = sc.nextLine().trim();
        
        dbConfig.print("Enter total amount due: ");
        String totalAmountDue = sc.nextLine().trim();
        
        dbConfig.print("Enter session status (Active/Completed/Cancelled): ");
        String sessionStatus = sc.nextLine().trim();
        
        
        dbConfig.addTollSession(carId, spotId, entryTime, tollRateApplied, totalAmountDue, sessionStatus);
    }
    

    private static void updateTollSession(Scanner sc) {
        dbConfig.println("=== UPDATE TOLL SESSION (EXIT) ===");
        sc.nextLine(); 
        
        dbConfig.print("Enter session ID to update: ");
        int sessionId = sc.nextInt();
        
        sc.nextLine();
        dbConfig.print("Enter exit time: ");
        String exitTime = sc.nextLine().trim();
        
        dbConfig.print("Enter new session status (Active/Completed/Cancelled): ");
        String sessionStatus = sc.nextLine().trim();
        

        dbConfig.updateTollSession(sessionId, exitTime, sessionStatus);
    }
    

    private static void viewTollSessionsByStatus(Scanner sc) {
        dbConfig.println("=== VIEW TOLL SESSIONS BY STATUS ===");
        sc.nextLine();
        
        dbConfig.print("Enter status (Active/Completed/Cancelled): ");
        String status = sc.nextLine().trim();
        
        dbConfig.println("=== TOLL SESSIONS WITH STATUS: " + status + " ===");
        dbConfig.viewTollSessionsByStatus(status);
    }
    
    private static void viewTollSessionsByCarId(Scanner sc) {
        dbConfig.println("=== VIEW TOLL SESSIONS BY CAR ID ===");
        sc.nextLine(); 
        
        dbConfig.print("Enter car ID: ");
        int carId = sc.nextInt();
        
        dbConfig.println("=== TOLL SESSIONS FOR CAR ID: " + carId + " ===");
        List<Map<String, Object>> sessions = dbConfig.getTollSessionsByCarId(carId);
        
        if (sessions.isEmpty()) {
            dbConfig.println("No toll sessions found for car ID: " + carId);
        } else {
            String[] headers = {"Session ID", "Car ID", "Spot ID", "Entry Time", "Exit Time", "Toll Rate", "Amount Due", "Status"};
            String[] columns = {"session_id", "car_id", "spot_id", "entry_time", "exit_time", "toll_rate_applied", "total_amount_due", "session_status"};
            
            System.out.print("| ");
            for (String header : headers) {
                System.out.printf("%-15s | ", header);
            }
            System.out.println();
            
            for (Map<String, Object> session : sessions) {
                System.out.print("| ");
                for (String column : columns) {
                    String value = session.get(column).toString();
                    System.out.printf("%-15s | ", value != null ? value : "");
                }
                System.out.println();
            }
  
        }
    }
    
    private static void deleteTollSession(Scanner sc) {
        dbConfig.println("=== DELETE TOLL SESSION ===");
        sc.nextLine(); 
        
        dbConfig.print("Enter session ID to delete: ");
        int sessionId = sc.nextInt();
        
        dbConfig.print("Are you sure you want to delete session ID " + sessionId + "? (Y/N): ");
        sc.nextLine(); 
        char confirm = sc.nextLine().charAt(0);
        
        if (confirm == 'Y' || confirm == 'y') {
            int affected = dbConfig.deleteTollSession(sessionId);
            if (affected > 0) {
                dbConfig.println("Toll session deleted successfully!");
            } else {
                dbConfig.println("No toll session found with ID: " + sessionId);
            }
        } else {
            dbConfig.println("Deletion cancelled.");
        }
    }
}