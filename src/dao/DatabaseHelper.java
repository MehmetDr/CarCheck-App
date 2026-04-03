package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseHelper {

    // Database URL for SQLite. It will be created in the root of our project directory.
    private static final String URL = "jdbc:sqlite:car_check.db";

    /**
     * Connect to the SQLite database
     *
     * @return the Connection object
     */
    public static Connection connect() {
        Connection conn = null;
        try {
            Class.forName("org.sqlite.JDBC");
            conn = DriverManager.getConnection(URL);
        } catch (ClassNotFoundException e) {
            System.out.println("SQLite JDBC driver not found: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("Connection error: " + e.getMessage());
        }
        return conn;
    }

    /**
     * Initialize the database and create all necessary tables if they don't exist.
     */
    public static void initializeDatabase() {
        // SQL statement for creating the customers table
        String sqlCreateCustomers = "CREATE TABLE IF NOT EXISTS customers (\n"
                + " id integer PRIMARY KEY AUTOINCREMENT,\n"
                + " first_name text NOT NULL,\n"
                + " last_name text NOT NULL,\n"
                + " phone text,\n"
                + " email text\n"
                + ");";

        // SQL statement for creating the companies table
        String sqlCreateCompanies = "CREATE TABLE IF NOT EXISTS companies (\n"
                + " id integer PRIMARY KEY AUTOINCREMENT,\n"
                + " name text NOT NULL,\n"
                + " address text,\n"
                + " phone text\n"
                + ");";

        // SQL statement for creating the application users table (Auth & Roles)
        String sqlCreateUsers = "CREATE TABLE IF NOT EXISTS users (\n"
                + " id integer PRIMARY KEY AUTOINCREMENT,\n"
                + " username text NOT NULL UNIQUE,\n"
                + " password text NOT NULL,\n"
                + " role text NOT NULL,\n" // "OWNER" or "EMPLOYEE" etc.
                + " full_name text NOT NULL,\n"
                + " company_id integer,\n"
                + " FOREIGN KEY (company_id) REFERENCES companies (id)\n"
                + ");";

        // SQL statement for creating the mechanics table
        String sqlCreateMechanics = "CREATE TABLE IF NOT EXISTS mechanics (\n"
                + " id integer PRIMARY KEY AUTOINCREMENT,\n"
                + " first_name text NOT NULL,\n"
                + " last_name text NOT NULL,\n"
                + " company_id integer,\n"
                + " FOREIGN KEY (company_id) REFERENCES companies (id)\n"
                + ");";

        // SQL statement for creating the vehicles table
        String sqlCreateVehicles = "CREATE TABLE IF NOT EXISTS vehicles (\n"
                + " id integer PRIMARY KEY AUTOINCREMENT,\n"
                + " license_plate text NOT NULL UNIQUE,\n"
                + " chassis_number text NOT NULL UNIQUE,\n"
                + " brand text NOT NULL,\n"
                + " model text NOT NULL,\n"
                + " year integer NOT NULL,\n"
                + " mileage integer NOT NULL,\n"
                + " last_maintenance_date text,\n"
                + " customer_id integer,\n"
                + " FOREIGN KEY (customer_id) REFERENCES customers (id)\n"
                + ");";

        // SQL statement for creating the car_parts catalog table
        String sqlCreateCarParts = "CREATE TABLE IF NOT EXISTS car_parts (\n"
                + " id integer PRIMARY KEY AUTOINCREMENT,\n"
                + " name text NOT NULL,\n"
                + " features_description text\n"
                + ");";

        // SQL statement for creating the vehicle_replaced_parts junction table
        String sqlCreateReplacedParts = "CREATE TABLE IF NOT EXISTS vehicle_replaced_parts (\n"
                + " id integer PRIMARY KEY AUTOINCREMENT,\n"
                + " vehicle_id integer NOT NULL,\n"
                + " part_id integer NOT NULL,\n"
                + " mechanic_id integer,\n"
                + " company_id integer,\n"
                + " replacement_date text NOT NULL,\n"
                + " notes text,\n"
                + " price REAL DEFAULT 0.0,\n"
                + " labor_cost REAL DEFAULT 0.0,\n"
                + " FOREIGN KEY (vehicle_id) REFERENCES vehicles (id),\n"
                + " FOREIGN KEY (part_id) REFERENCES car_parts (id),\n"
                + " FOREIGN KEY (mechanic_id) REFERENCES mechanics (id),\n"
                + " FOREIGN KEY (company_id) REFERENCES companies (id)\n"
                + ");";

        try (Connection conn = connect()) {
            if (conn != null) {
                try (Statement stmt = conn.createStatement()) {
                    // Execute all create table queries (Order matters for Foreign Keys!)
                    stmt.execute(sqlCreateCompanies);
                    stmt.execute(sqlCreateUsers); // New table for login/authentication
                    stmt.execute(sqlCreateCustomers);
                    stmt.execute(sqlCreateMechanics);
                    stmt.execute(sqlCreateVehicles);
                    stmt.execute(sqlCreateCarParts);
                    stmt.execute(sqlCreateReplacedParts);
                    
                    // Run Alter commands for backward compatibility safely
                    try { stmt.execute("ALTER TABLE vehicle_replaced_parts ADD COLUMN price REAL DEFAULT 0.0"); } catch (SQLException ignore) {}
                    try { stmt.execute("ALTER TABLE vehicle_replaced_parts ADD COLUMN labor_cost REAL DEFAULT 0.0"); } catch (SQLException ignore) {}
                    
                    System.out.println("Database tables have been initialized (including 'users').");
                }
            }
        } catch (SQLException e) {
            System.out.println("Database initialization error: " + e.getMessage());
        }
    }
}
