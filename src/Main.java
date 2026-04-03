import dao.*;
import models.*;
import com.formdev.flatlaf.FlatDarkLaf;
import javax.swing.UIManager;

public class Main {
    public static void main(String[] args) {
        System.out.println("Starting Car Check Application Initialization...");
        
        // 1. Initialize DB
        DatabaseHelper.initializeDatabase();
        
        // 2. Add Company
        CompanyDAO companyDAO = new CompanyDAO();
        companyDAO.insert(new Company(0, "Auto Fix Garage", "Main St. 123", "555-0101"));

        // 3. User Authentication & Roles Test
        UserDAO userDAO = new UserDAO();
        // Add a Company Owner
        userDAO.insert(new User(0, "boss", "admin123", "OWNER", 1, "Mr. Smith (Owner)"));
        // Add an Employee
        userDAO.insert(new User(0, "emp1", "pass1", "EMPLOYEE", 1, "John Doe (Mechanic)"));
        
        // 4. Setup Theme & Launch Desktop UI
        System.out.println("Applying FlatLaf Dark Theme...");
        try {
            UIManager.setLookAndFeel(new FlatDarkLaf());
            // Optional: Make corners slightly rounded
            UIManager.put("Button.arc", 10);
            UIManager.put("Component.arc", 10);
            UIManager.put("ProgressBar.arc", 10);
            UIManager.put("TextComponent.arc", 10);
        } catch (Exception ex) {
            System.err.println("Failed to initialize LaF");
        }
        
        System.out.println("Launching User Interface...");
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new ui.LoginFrame().setVisible(true);
            }
        });
    }
}
