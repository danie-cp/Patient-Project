/**
 * @authors: Daniela Cruz Perez, Alex Czapla, John Rogers
 * Patient Project
 * Date: 12/06/2024
 * Description: Plastic Surgery Practice user interface; view, add, update, delete tables
 * Input: new data; patient id
 * Output: database, error handling
 *
 */
package sakila;
import java.sql.*;
import java.util.Scanner;

public class PatientProject {
    // Cleaned out to make DriveManger more readability/writeability
    private static final String DB_URL = "jdbc:mysql://localhost:3306/sakila?useSSL=false";
    private static final String DB_User = "root";
    private static final String DB_Password = "ENTER PASSWORD HERE";


    public static void main(String args[]) {
        Connection con = null;
        Scanner scanner = new Scanner(System.in);

        try {
            Class.forName("com.mysql.jdbc.Driver");
            con = DriverManager.getConnection(DB_URL, DB_User, DB_Password);

            while (true) {
                // Display table menu for user
                Scanner sc = new Scanner(System.in);
                System.out.println("Select Table to alter");
                System.out.println("1. Patient");
                System.out.println("2. Patient History");
                System.out.println("3. Procedures");
                System.out.println("4. Exit");
                String table = scanner.nextLine();

                //Checks valid input if it's non-integer
                if (!isInteger(table)) {
                    System.out.println("Invalid input. Please enter a number between 1 and 4.");
                    continue;
                }
                //Converts user input as integer
                int select = Integer.parseInt(table);
                //checks if input is out of bounds
                if (select < 1 || select > 4) {
                    System.out.println("Invalid input. Please enter a number between 1 and 4.");
                    continue;
                }
                //Ends program
                if (select == 4) {
                    System.out.println("Exiting...");
                    return;
                }

                //Display menu for user

                System.out.println("1. View");
                System.out.println("2. Add");
                System.out.println("3. Update");
                System.out.println("4. Delete");
                System.out.println("5. Exit");
                System.out.print("\nChoose an option: ");
                String input = scanner.nextLine();

                //Checks valid input if it's non-integer
                if (!isInteger(input)) {
                    System.out.println("Invalid input. Must enter a number between 1 and 5");
                    continue;
                }
                //Converts user input as integer
                int choice = Integer.parseInt(input);


                //calls table functions
                switch (select) {
                    case 1:
                        patient(choice);
                        break;
                    case 2:
                        patientHistory(choice);
                        break;
                    case 3:
                        Procedure(choice);
                        break;
                }
        }
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            try {
                con.close();
            } catch (Exception ex) {
                System.out.println(ex);
            }

        }
    }

    //Patient table function calls adjacent  action functions
    private static void patient(int choice) throws SQLException {
        Connection con = DriverManager.getConnection(DB_URL, DB_User, DB_Password);
        try {
            Scanner scanner = new Scanner(System.in);
            switch (choice) {
                case 1:
                    viewPatient(con);
                    break;
                case 2:
                    addPatient(con, scanner);
                    break;
                case 3:
                    System.out.print("Enter Patient ID to update: ");
                    int updateId = scanner.nextInt();
                    scanner.nextLine();
                    updatePatient(con, scanner, updateId);
                    break;
                case 4:
                    System.out.print("Enter Patient ID to delete: ");
                    int deleteId = scanner.nextInt();
                    deletePatient(con, deleteId);
                    break;
                case 5:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
            // Catch exception errors to show what occured than trying find out the answer with no hints
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            try {
                con.close();
            } catch (Exception ex) {
                System.out.println(ex);
            }
        }
    }

    //PatientHistory table function calls adjacent  action functions
    private static void patientHistory(int choice) throws SQLException {
        Connection con = DriverManager.getConnection(DB_URL, DB_User, DB_Password);

        try {
            Scanner scanner = new Scanner(System.in);
            switch (choice) {
                case 1:
                    viewPatientHistory(con);
                    break;
                case 2:
                    addpatientHistory(con, scanner);
                    break;
                case 3:
                    System.out.print("Enter Patient ID to update: ");
                    int updateId = scanner.nextInt();
                    scanner.nextLine();
                    updatePatientHistory(con, scanner, updateId);
                    break;
                case 4:
                    System.out.print("Enter Patient ID to delete: ");
                    int deleteId = scanner.nextInt();
                    deletePatientHistory(con, deleteId);
                    break;
                case 5:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice.");

            }
            // Catch exception errors to show what occured than trying find out the answer with no hints
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            try {
                con.close();
            } catch (Exception ex) {
                System.out.println(ex);
            }
        }
    }

    //Procedure table function calls adjacent action functions
    private static void Procedure(int choice) throws SQLException {
        Connection con = DriverManager.getConnection(DB_URL, DB_User, DB_Password);

        try {
            Scanner scanner = new Scanner(System.in);
            switch (choice) {
                case 1:
                    viewProcedure(con);
                    break;
                case 2:
                    addProcedure(con, scanner);
                    break;
                case 3:
                    System.out.print("Enter Procedure ID to update: ");
                    int procedureId = scanner.nextInt();
                    scanner.nextLine();
                    updateProcedure(con, scanner, procedureId);
                    break;
                case 4:
                    System.out.print("Enter Procedure ID to delete: ");
                    int deleteId = scanner.nextInt();
                    deleteProcedure(con, deleteId);
                    break;
                case 5:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
            // Catch exception errors to show what occured than trying find out the answer with no hints
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            try {
                con.close();
            } catch (Exception ex) {
                System.out.println(ex);
            }
        }
    }

    //view Patient table
    private static void viewPatient(Connection con) throws SQLException {
        String query = "SELECT patient_id, first_name, last_name, dob, sex, marital_status, phone_number, adr, state, SSN FROM Patient";
        Statement stmt = con.createStatement();
        ResultSet rs = stmt.executeQuery(query);

        while (rs.next()) {
            int patientId = rs.getInt("patient_id"); // Correct column name
            String firstName = rs.getString("first_name");
            String lastName = rs.getString("last_name");
            Date dob = rs.getDate("dob");
            String sex = rs.getString("sex");
            String mStatus = rs.getString("marital_status");
            String pNumber = rs.getString("phone_number");
            String adr = rs.getString("adr");
            String state = rs.getString("state");
            String SSN = rs.getString("SSN");


            System.out.println("ID: " + patientId + ", Name: " + firstName + " " + lastName +
                    ", Date of Birth: " + dob + ", sex: " + sex + ", Marital Status: " + mStatus +
                    ", Phone Number: " + pNumber + ", address: " + adr + ", state: " + state + ", SSN: " + SSN);
        }
    }
    //view Patient History Table
    private static void viewPatientHistory(Connection con) throws SQLException {
        String query = "SELECT patientHistory_id, patient_firstname, patient_lastname, visit_date, diagnosis FROM Patient_History";
        Statement stmt = con.createStatement();
        ResultSet rs = stmt.executeQuery(query);

        while (rs.next()) {
            int patientId = rs.getInt("patientHistory_id"); // Correct column name
            String firstName = rs.getString("patient_firstname");
            String lastName = rs.getString("patient_lastname");
            Date visitDate = rs.getDate("visit_date");
            String diagnosis = rs.getString("diagnosis");

            System.out.println("ID: " + patientId + ", Name: " + firstName + " " + lastName +
                    ", Visit Date: " + visitDate + ", Diagnosis: " + diagnosis);
        }
    }
    //view Procedure table
    private static void viewProcedure(Connection con) throws SQLException {
        String query = "SELECT procedure_id, procedure_name, procedure_date, doctor_name, doctor_id, procedure_cost, Duration, Follow_Up_Date, procedure_notes FROM plasticSurgery_procedures";
        Statement stmt = con.createStatement();
        ResultSet rs = stmt.executeQuery(query);

        while (rs.next()) {
            int procedureId = rs.getInt("procedure_id");
            String procedureName = rs.getString("procedure_name");
            Date procedureDate = rs.getDate("procedure_date");
            String doctorName = rs.getString("doctor_name");
            int doctorId = rs.getInt("doctor_id");
            double procedureCost = rs.getDouble("procedure_cost");
            int duration = rs.getInt("Duration");
            Date followUpDate = rs.getDate("Follow_Up_Date");
            String procedureNotes = rs.getString("procedure_notes");

            System.out.println("ID: " + procedureId + ", Name: " + procedureName + ", Procedure Date: " + procedureDate +
                    ", Doctor Name: " + doctorName + ", Doctor ID: " + doctorId + ", Procedure Cost: " + procedureCost +
                    ", Duration: " + duration + " minutes, Follow-Up Date: " + followUpDate +
                    ", Procedure Notes: " + procedureNotes) ;
        }
    }


    //add Patient in Patient table
    private static void addPatient(Connection con, Scanner scanner) throws SQLException {
        try {
            Statement stmt = con.createStatement();
            System.out.println("Enter First Name");
            String Name = scanner.nextLine();
            System.out.println("Enter Last Name");
            String LastName = scanner.nextLine();
            String dob;
            while (true) {
                System.out.println("Enter d.o.b (YYYY/MM/DD)");
                dob = scanner.nextLine();
                try {                                   //ensures valid date input
                    java.sql.Date.valueOf(dob);
                    break;
                } catch (IllegalArgumentException e) {
                    System.out.println("invalid data format. Please enter in (YYYY-MM-DD)");
                }
            }
            String Sex;
            while (true) {
                System.out.println("Enter Sex: M or F");
                Sex = scanner.nextLine().toUpperCase();
                if (Sex.equals("F") || (Sex.equals("M"))) {          //ensures valid data input
                    break;
                } else {
                    System.out.println("Please enter a valid option 'M' or 'F'");
                }
            }
            String MStatus;
            while (true) {
                System.out.println("Enter Martial Status: 'W' (Widow), 'M' (Married), 'D' (Divorced) 'S' (Single)");
                MStatus = scanner.nextLine().toUpperCase();
                if (MStatus.equals("W") || (MStatus.equals("M")) || (MStatus.equals("D")) || (MStatus.equals("S"))) {              //ensures valid data input
                    break;
                } else {
                    System.out.println("Please enter a valid option 'W' or 'M', 'D' or 'S'");
                }
            }

            String Number;
            while (true) {
                System.out.println("Enter Phone Number");
                Number = scanner.nextLine();
                if (Number.length() == 10 && Number.matches("\\d{10}")) {                 //ensures valid data input
                    break;
                } else {
                    System.out.println("Invalid Phone Number. It must be exactly 10 digits.");
                }
            }

            System.out.println("Enter Address");
            String adr = scanner.nextLine();

            String state;
            while (true) {
                System.out.println("Enter State");                               //ensures valid data input
                state = scanner.nextLine().toUpperCase();
                if (state.length() == 2) {
                    break;
                } else {
                    System.out.println("Invalid state. It must be exactly 2 digits.");
                }
            }
            String SSN;
            while (true) {
                System.out.println("Enter SSN");
                SSN = scanner.nextLine();
                if (SSN.length() == 9 && SSN.matches("\\d{9}")) {           //ensures valid data input
                    break;
                } else {
                    System.out.println("Invalid SSN. It must be exactly 9 digits.");
                }
            }

            String sql = "INSERT INTO patient (first_name, last_name, dob, sex, marital_status, phone_number, adr, state, SSN) " +
                    "VALUES ('" + Name + "', '" + LastName + "', '" + dob + "', '" + Sex + "', '" + MStatus +
                    "', '" + Number + "', '" + adr + "', '" + state + "', '" + SSN + "')";

            stmt.executeUpdate(sql);
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            try {
                con.close();
            } catch (Exception ex) {
                System.out.println(ex);
            }
        }
    }

    //add Patient in patient history table
        private static void addpatientHistory(Connection con, Scanner scanner) throws SQLException {
        try {
        System.out.print("Enter first name: ");
        String firstName = scanner.nextLine();
        System.out.print("Enter last name: ");
        String lastName = scanner.nextLine();
        String visitDate;
        while(true) {
        System.out.print("Enter visit date (YYYY-MM-DD): ");
        visitDate = scanner.nextLine();
                try {                                                           //ensures valid date input
                    java.sql.Date.valueOf(visitDate);
                    break;
                } catch (IllegalArgumentException e) {
                    System.out.println("invalid data format. Please enter in (YYYY-MM-DD)");
                }
            }

        System.out.print("Enter diagnosis: ");
        String diagnosis = scanner.nextLine();

        String query = "INSERT INTO patient_history (patient_firstname, patient_lastname, visit_date, diagnosis) VALUES (?, ?, ?, ?)";
        try (PreparedStatement pstmt = con.prepareStatement(query)) {
            pstmt.setString(1, firstName);
            pstmt.setString(2, lastName);
            pstmt.setDate(3, Date.valueOf(visitDate));
            pstmt.setString(4, diagnosis);
            pstmt.executeUpdate();
            System.out.println("Patient added successfully.");
        }
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            try {
                con.close();
            } catch (Exception ex) {
                System.out.println(ex);
            }
        }
        }
        //add patient in procedure table
        private static void addProcedure(Connection con, Scanner scanner) throws SQLException {
            try {
                System.out.print("Enter procedure name: ");
                String procedureName = scanner.nextLine();
                System.out.print("Enter doctor name: ");
                String doctorName = scanner.nextLine();
                int doctorId;
                while (true) {
                    System.out.print("Enter doctor ID: ");
                    if (scanner.hasNextInt()) {
                        doctorId = scanner.nextInt();
                        scanner.nextLine();
                        break;
                    } else {
                        String invalidInput = scanner.nextLine();
                        System.out.println("Invalid input. Please enter a valid number (integer only).");
                    }
                }
                double procedureCost;
                while (true) {
                    System.out.print("Enter procedure cost: ");
                    if (scanner.hasNextDouble()) {
                        procedureCost = scanner.nextDouble();
                        scanner.nextLine();
                        break;
                    } else {
                        String invalidInput = scanner.nextLine();
                        System.out.println("Invalid input. Please enter a valid number.");
                    }
                }

                String duration;
                while(true) {
                System.out.print("Enter duration (HH:MM:SS): ");
                duration = scanner.nextLine();
                    try {                                                           //ensures valid date input
                        java.sql.Time.valueOf(duration);
                        break;
                    } catch (IllegalArgumentException e) {
                        System.out.println("invalid time format. Please enter in (HH:MM:SS)");
                    }
                }

                String followUpDate;
                while(true) {
                System.out.print("Enter follow-up date (YYYY-MM-DD): ");
                followUpDate = scanner.nextLine();
                    try {                                                           //ensures valid date input
                        java.sql.Date.valueOf(followUpDate);
                        break;
                    } catch (IllegalArgumentException e) {
                        System.out.println("invalid data format. Please enter in (YYYY-MM-DD)");
                    }
                }
                System.out.print("Enter procedure notes: ");
                String procedureNotes = scanner.nextLine();
                String procedureDate;
                while(true) {
                System.out.print("Enter procedure date (YYYY-MM-DD): ");
                procedureDate = scanner.nextLine();
                    try {                                                           //ensures valid date input
                        java.sql.Date.valueOf(procedureDate);
                        break;
                    } catch (IllegalArgumentException e) {
                        System.out.println("invalid data format. Please enter in (YYYY-MM-DD)");
                    }
                }

                String query = "INSERT INTO plasticSurgery_procedures (procedure_name,doctor_name, doctor_id, procedure_cost, Duration, Follow_Up_Date, procedure_notes, procedure_date) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
                try (PreparedStatement pstmt = con.prepareStatement(query)) {
                    pstmt.setString(1, procedureName);
                    pstmt.setString(2, doctorName);
                    pstmt.setInt(3, doctorId);
                    pstmt.setDouble(4, procedureCost);
                    pstmt.setString(5, duration);
                    pstmt.setDate(6, Date.valueOf(followUpDate));
                    pstmt.setString(7, procedureNotes);
                    pstmt.setDate(8, Date.valueOf(procedureDate));
                    pstmt.executeUpdate();
                    System.out.println("Procedure added successfully.");
                }
            } catch (Exception e) {
                System.out.println(e);
            } finally {
                try {
                    con.close();
                } catch (Exception ex) {
                    System.out.println(ex);
                }
            }
        }


        //update patient in patient table
        private static void updatePatient(Connection con, Scanner scanner, int patientId) throws SQLException {
        try {
            Statement stmt = con.createStatement();
            String var = null;

            while (true) {
                //display menu to user
                System.out.println("Enter column variable you wish to update.\n1. first_name'\n2. last_name\n3. dob\n4. sex\n5. marital_status\n" +
                        "6. phone_number\n7. adr\n8. state\n9. SSN\n10. done' when finished");
                String input = scanner.nextLine();

                //Checks valid input if it's non-integer
                if (!isInteger(input)) {
                    System.out.println("Invalid input. Please enter a number between 1 and 10");
                    continue;
                }
                //Converts user input as integer
                int choice = Integer.parseInt(input);

                if (choice ==10) {
                    return;
                }
                if (choice >10 || choice <1) {
                    System.out.println("Please enter a number between 1 and 10");
                    continue;
                }
                System.out.println("Enter update information");
                String update = scanner.nextLine();

                //converts 'var' to column variable
                switch (choice) {
                    case 1:
                        var = "first_name";
                        break;
                    case 2:
                        var = "last_name";
                        break;
                    case 3:
                        var = "dob";
                        while (true) {
                            try {
                                java.sql.Date.valueOf(update);
                                break;
                            } catch (IllegalArgumentException e) {
                                System.out.println("Invalid data format.");
                                System.out.print("Enter the date in format YYYY-MM-DD: ");
                                update = scanner.nextLine();
                            }
                        }
                        break;
                    case 4:
                        var = "sex";
                        update = update.toUpperCase();
                        if (!update.equals("F") && (!update.equals("M"))) {
                            System.out.println("Please enter a valid option 'M' or 'F'");
                            continue;
                        }
                        break;
                    case 5:
                        var = "marital_status";
                        update = update.toUpperCase();
                        if (!update.equals("W") && (!update.equals("M")) && (!update.equals("D")) && (!update.equals("S"))) {
                            System.out.println("Please enter a valid option 'W' or 'M', 'D' or 'S'");
                            continue;
                        }
                        break;
                    case 6:
                        var = "phone_number";
                        if (update.length() != 10 || !update.matches("\\d{10}")) {
                            System.out.println("Invalid Phone Number. It must be exactly 10 digits.");
                            continue;
                        }
                        break;
                    case 7:
                        var = "adr";
                        break;
                    case 8:
                        var = "state";
                        update = update.toUpperCase();
                        if (update.length() != 2) {
                            System.out.println("Invalid state. It must be exactly 2 digits.");
                            continue;
                        }
                        break;
                    case 9:
                        var = "SSN";
                        if (update.length() != 9 || !update.matches("\\d{9}")) {
                            System.out.println("Invalid SSN. It must be exactly 9 digits.");
                            continue;
                        }
                        break;
                    case 10:
                        return;
                    default:
                        System.out.println("Invalid choice. ");
                        continue;
                }


                String query = "SELECT " + var + " FROM Patient";
                String sql = "UPDATE Patient SET " + var + " = '" + update + "' WHERE patient_id = " + patientId;
                int rowsUpdated = stmt.executeUpdate(sql);
                System.out.println(rowsUpdated + " row(s) updated.");
                ResultSet rs = stmt.executeQuery(query);

            }

        } catch (Exception e) {
            System.out.println(e);
        } finally {
            try {
                con.close();
            } catch (Exception ex) {
                System.out.println(ex);
            }
        }
    }

    //update patient in patient history table
    private static void updatePatientHistory(Connection con, Scanner scanner, int patientId) throws SQLException {
        try {
            Statement stmt = con.createStatement();
            String var;
                while (true) {
                    //display menu to user
                    System.out.println("Enter column variable you wish to update.\n1. 'first name'\n2. 'last name'\n3. 'visit date'\n4. 'diagnosis'\n5. 'done' when finished");
                    String input = scanner.nextLine();

                    //Checks valid input if it's non-integer
                    if (!isInteger(input)) {
                        System.out.println("Invalid input. Please enter a number between 1 and 5");
                        continue;
                    }
                    //Converts user input as integer
                    int choice = Integer.parseInt(input);
                    if (choice == 5) {
                        return;
                    }
                    if (choice >5 || choice <1) {
                        System.out.println("Please enter a number between 1 and 5");
                        continue;
                    }
                    System.out.println("Enter update information");
                    String update = scanner.nextLine();

                    switch (choice) {
                        case 1:
                            var = " patient_firstname";
                            break;
                        case 2:
                            var = "patient_lastname";
                            break;
                        case 3:
                            var = "visit_date";
                            while (true) {
                                try {
                                    java.sql.Date.valueOf(update);
                                    break;
                                } catch (IllegalArgumentException e) {
                                    System.out.println("Invalid data format.");
                                    System.out.print("Enter the date in format YYYY-MM-DD: ");
                                    update = scanner.nextLine();
                                }
                            }
                            break;
                        case 4:
                            var = "diagnosis";
                            break;
                        case 5:
                            return;
                        default:
                            System.out.println("Invalid choice.");
                            continue;
                    }
                    String query = "SELECT " + var + " FROM patient_history";
                    String sql = "UPDATE patient_history SET " + var + " = '" + update + "' WHERE patientHistory_id = " + patientId;
                    int rowsUpdated = stmt.executeUpdate(sql);
                    System.out.println(rowsUpdated + " row(s) updated.");
                    ResultSet rs = stmt.executeQuery(query);
                }

        } catch (Exception e) {
            System.out.println(e);
        } finally {
            try {
                con.close();
            } catch (Exception ex) {
                System.out.println(ex);
            }
        }
    }

    //update procedure
    private static void updateProcedure(Connection con, Scanner scanner, int procedureId) throws SQLException {
        try {
            Statement stmt = con.createStatement();
            String var;
            while (true) {
                //display menu to user
                System.out.println("Enter column variable you wish to update.\n1. procedure name\n2. procedure date\n3. doctor name\n4. doctor id\n5. procedure cost\n" +
                        "6. duration\n7. follow-up date\n8. procedure notes\n9. done when finished");
                String input = scanner.nextLine();

                //Checks valid input if it's non-integer
                if (!isInteger(input)) {
                    System.out.println("Invalid input. Please enter a number between 1 and 9");
                    continue;
                }
                //Converts user input as integer
                int choice = Integer.parseInt(input);
                if (choice == 9) {
                    return;
                }
                if (choice >9 || choice <1) {
                    System.out.println("Please enter a number between 1 and 9");
                    continue;
                }
                System.out.println("Enter update information");
                String update = scanner.nextLine();

                switch (choice) {
                    case 1:
                        var = "procedure_name";
                        break;
                    case 2:
                        var = "procedure_date";
                        while (true) {
                            try {
                                java.sql.Date.valueOf(update);
                                break;
                            } catch (IllegalArgumentException e) {
                                System.out.println("Invalid data format.");
                                System.out.print("Enter the date in format YYYY-MM-DD: ");
                                update = scanner.nextLine();
                            }
                        }
                        break;
                    case 3:
                        var = "doctor_name";
                        break;
                    case 4:
                        var = "doctor_id";
                        if (!isInteger(update)) {
                            System.out.println("Invalid input. Please enter a integer");
                            continue;
                        }
                        break;
                    case 5:
                        var = "procedure_cost";
                        try {
                            //parse the string as a double
                            double value = Double.parseDouble(update);
                            System.out.println("The value is a valid double: " + value);
                            update = String.valueOf(value);       //reverts to string if valid
                            break;
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid input. Please enter a valid number");
                            continue;
                        }

                    case 6:
                        var = "Duration";
                        while(true) {
                            try {                                                           //ensures valid date input
                                java.sql.Time.valueOf(update);
                                break;
                            } catch (IllegalArgumentException e) {
                                System.out.println("invalid time format.");
                                System.out.print("Enter the time in format HH:MM:SS : ");
                                update = scanner.nextLine();
                            }
                        }
                        break;
                    case 7:
                        var = "Follow_Up_Date";
                        while (true) {
                            try {
                                java.sql.Date.valueOf(update);
                                break;
                            } catch (IllegalArgumentException e) {
                                System.out.println("Invalid data format.");
                                System.out.print("Enter the date in format YYYY-MM-DD: ");
                                update = scanner.nextLine();
                            }
                        }
                        break;
                    case 8:
                        var = "procedure_notes";
                        break;
                    case 9:
                        return;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                        continue;
                }

                String query = "SELECT " + var + " FROM plasticSurgery_procedures";
                String sql = "UPDATE plasticSurgery_procedures SET " + var + " = '" + update + "' WHERE procedure_id = " + procedureId;
                int rowsUpdated = stmt.executeUpdate(sql);
                System.out.println(rowsUpdated + " row(s) updated.");
                ResultSet rs = stmt.executeQuery(query);
            }

        } catch (Exception e) {
            System.out.println(e);
        } finally {
            try {
                con.close();
            } catch (Exception ex) {
                System.out.println(ex);
            }
        }
    }

    //Delete Patient
    private static void deletePatient(Connection con, int patientId) throws SQLException {
        try {
        Statement stmt = con.createStatement();
        String sql = "DELETE FROM Patient " + "WHERE patient_id = " + patientId;
        int rowsDeleted = stmt.executeUpdate(sql);
            System.out.println(rowsDeleted + " row(s) deleted.");

    } catch (Exception e) {
            System.out.println(e);
        } finally {
            try {
                con.close();
            } catch (Exception ex) {
                System.out.println(ex);
            }
        }
        }
        //delete patient history
        private static void deletePatientHistory(Connection con, int patientId) throws SQLException {
        try {
            String query = "DELETE FROM patient_history WHERE patientHistory_id = ?";
            try (PreparedStatement pstmt = con.prepareStatement(query)) {
                pstmt.setInt(1, patientId);

                int rowsDeleted = pstmt.executeUpdate();
                System.out.println(rowsDeleted + " row(s) deleted.");
            }
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            try {
                con.close();
            } catch (Exception ex) {
                System.out.println(ex);
            }
        }
    }

    //delete procedure
    private static void deleteProcedure(Connection con, int procedureId) throws SQLException {
        try {
            String query = "DELETE FROM plasticSurgery_procedures WHERE procedure_id = ?";
            try (PreparedStatement pstmt = con.prepareStatement(query)) {
                pstmt.setInt(1, procedureId);

                int rowsDeleted = pstmt.executeUpdate();
                System.out.println(rowsDeleted + " row(s) deleted.");
            }
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            try {
                con.close();
            } catch (Exception ex) {
                System.out.println(ex);
            }
        }
    }


    //Helper method if user uses non-integer values as one of options
    private static boolean isInteger(String input) {
        try {
            Integer.parseInt(input);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}





