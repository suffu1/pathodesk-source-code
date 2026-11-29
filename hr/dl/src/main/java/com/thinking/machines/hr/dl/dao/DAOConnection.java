package com.thinking.machines.hr.dl.dao;
import com.thinking.machines.hr.dl.exceptions.*;
import java.sql.*;
import java.util.Properties;
import java.io.*;
public class DAOConnection
{
private DAOConnection(){}
public static Connection getConnection() throws DAOException
{
try
{
Connection connection;
String userHome = System.getProperty("user.home");
File appFolder=new File(userHome,"Pathodesk_Data");
 
if(appFolder.exists()==false)   
{
    appFolder.mkdirs();
}
File dbFile=new File(appFolder,"pathodesk.db");
String dbUrl="jdbc:sqlite:"+dbFile.getAbsolutePath().replace("\\","/")+"?cipher=sqlcipher&key=NagoriSufiyanFounderOfDakhniTechnologies@2468&legacy=4";
Class.forName("org.sqlite.JDBC");
Properties props = new Properties();

props.setProperty("pragma.cipher_page_size", "4096");
props.setProperty("pragma.kdf_iter", "256000");
props.setProperty("pragma.cipher_hmac_algorithm", "HMAC_SHA512");
 props.setProperty("pragma.cipher_kdf_algorithm", "PBKDF2_HMAC_SHA512");

            props.setProperty("password", "NagoriSufiyanFounderOfDakhniTechnologies@2468"); 
            props.setProperty("pragma.cipher_compatibility", "4");
             connection = DriverManager.getConnection(dbUrl);
             java.sql.Statement stmt = connection.createStatement();
createAllTables(connection);
// ----------------------------------

return connection;
}catch(Exception exception)
{
exception.printStackTrace();
throw new DAOException(exception.getMessage());
}
}

public static void createAllTables(java.sql.Connection connection) {
        try (java.sql.Statement stmt = connection.createStatement()) {
            
            // 1. Doctor Master
            stmt.execute("CREATE TABLE IF NOT EXISTS doctor_master ("
                    + "doctor_id INTEGER PRIMARY KEY AUTOINCREMENT, "
                    + "doctor_name VARCHAR(150) NOT NULL, "
                    + "degree VARCHAR(100), "
                    + "address1 VARCHAR(255), "
                    + "address2 VARCHAR(255), "
                    + "email_id VARCHAR(100), "
                    + "city VARCHAR(50), "
                    + "contact_no VARCHAR(20), "
                    + "commission_percentage DECIMAL(5,2) DEFAULT 0.00)");

            // 2. Test Group
            stmt.execute("CREATE TABLE IF NOT EXISTS test_group ("
                    + "group_id INTEGER PRIMARY KEY AUTOINCREMENT, "
                    + "group_name VARCHAR(100) NOT NULL UNIQUE, "
                    + "category VARCHAR(100))");

            // 3. Test Master (Depends on test_group)
            stmt.execute("CREATE TABLE IF NOT EXISTS test_master ("
                    + "test_id INTEGER PRIMARY KEY AUTOINCREMENT, "
                    + "group_id INT, "
                    + "test_name VARCHAR(150) NOT NULL, "
                    + "print_heading_name VARCHAR(150), "
                    + "short_name VARCHAR(50), "
                    + "mrp DECIMAL(10,2) DEFAULT 0.00, "
                    + "cost DECIMAL(10,2) DEFAULT 0.00, "
                    + "method VARCHAR(100), "
                    + "comments TEXT, "
                    + "FOREIGN KEY (group_id) REFERENCES test_group(group_id))");

            // 4. Test Parameters (Depends on test_master)
            stmt.execute("CREATE TABLE IF NOT EXISTS test_parameters ("
                    + "param_id INTEGER PRIMARY KEY AUTOINCREMENT, "
                    + "test_id INT, "
                    + "param_name VARCHAR(150) NOT NULL, "
                    + "unit VARCHAR(50), "
                    + "default_value VARCHAR(100), "
                    + "test_method VARCHAR(100), "
                    + "test_notes TEXT, "
                    + "machines_keyword VARCHAR(100), "
                    + "is_widal TINYINT(1) DEFAULT 0, "
                    + "is_title_bold TINYINT(1) DEFAULT 0, "
                    + "is_underline TINYINT(1) DEFAULT 0, "
                    + "is_dlc_formula TINYINT(1) DEFAULT 0, "
                    + "display_order INT DEFAULT 0, "
                    + "FOREIGN KEY (test_id) REFERENCES test_master(test_id) ON DELETE CASCADE)");

            // 5. Parameter Normal Ranges (Depends on test_parameters)
            stmt.execute("CREATE TABLE IF NOT EXISTS parameter_normal_ranges ("
                    + "range_id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, "
                    + "param_id INTEGER NOT NULL, "
                    + "gender TEXT, "
                    + "min_age INTEGER DEFAULT 0, "
                    + "max_age INTEGER DEFAULT 150, "
                    + "age_type TEXT, "
                    + "normal_range TEXT, "
                    + "min_result_val REAL, "
                    + "max_result_val REAL, "
                    + "FOREIGN KEY (param_id) REFERENCES test_parameters(param_id) ON DELETE CASCADE ON UPDATE CASCADE)");

            // 6. Patient Entry (Depends on doctor_master)
            stmt.execute("CREATE TABLE IF NOT EXISTS patient_entry ("
                    + "lab_no INTEGER PRIMARY KEY AUTOINCREMENT, "
                    + "title TEXT CHECK(title IN ('Mr', 'Mrs', 'Miss', 'Mast', 'Baby', 'Dr')), "
                    + "patient_name VARCHAR(150) NOT NULL, "
                    + "age INT, "
                    + "age_type TEXT CHECK(age_type IN ('Years', 'Months', 'Days')), "
                    + "gender TEXT CHECK(gender IN ('Male', 'Female')), "
                    + "mobile VARCHAR(20), "
                    + "doctor_id INT, "
                    + "collection_date DATETIME, "
                    + "received_date DATETIME, "
                    + "reporting_date DATETIME, "
                    + "sample_type TEXT CHECK(sample_type IN ('Blood', 'Stool', 'Urine', 'Sputum', 'Other')), "
                    + "total_cost DECIMAL(10,2) DEFAULT 0.00, "
                    + "extra_charges DECIMAL(10,2) DEFAULT 0.00, "
                    + "discount_percentage INT DEFAULT 0, "
                    + "discount_amount DECIMAL(10,2) DEFAULT 0.00, "
                    + "net_payable DECIMAL(10,2) DEFAULT 0.00, "
                    + "advance DECIMAL(10,2) DEFAULT 0.00, "
                    + "net_balance DECIMAL(10,2) DEFAULT 0.00, "
                    + "FOREIGN KEY (doctor_id) REFERENCES doctor_master(doctor_id))");

            // 7. Patient Test Details (Depends on patient_entry, test_master)
            stmt.execute("CREATE TABLE IF NOT EXISTS Patient_Test_Details ("
                    + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                    + "lab_no INTEGER NOT NULL, "
                    + "test_id INTEGER NOT NULL, "
                    + "test_type TEXT NOT NULL CHECK (test_type IN ('Single Test', 'Package')), "
                    + "rate DECIMAL(10,2) DEFAULT 0.00, "
                    + "FOREIGN KEY (lab_no) REFERENCES patient_entry(lab_no) ON DELETE CASCADE, "
                    + "FOREIGN KEY (test_id) REFERENCES test_master(test_id))");

            // 8. Patient Test Results (Depends on patient_entry, test_master, test_parameters)
            stmt.execute("CREATE TABLE IF NOT EXISTS patient_test_results ("
                    + "result_id INTEGER PRIMARY KEY AUTOINCREMENT, "
                    + "lab_no INT, "
                    + "test_id INT, "
                    + "param_id INT, "
                    + "observed_value VARCHAR(255), "
                    + "is_abnormal TINYINT(1) DEFAULT 0, "
                    + "FOREIGN KEY (lab_no) REFERENCES patient_entry(lab_no) ON DELETE CASCADE, "
                    + "FOREIGN KEY (test_id) REFERENCES test_master(test_id), "
                    + "FOREIGN KEY (param_id) REFERENCES test_parameters(param_id))");

            // 9. Transactions (Depends on patient_entry, doctor_master)
            stmt.execute("CREATE TABLE IF NOT EXISTS transactions ("
                    + "trans_id INTEGER PRIMARY KEY AUTOINCREMENT, "
                    + "trans_date DATETIME, "
                    + "lab_no INT, "
                    + "doctor_id INT, "
                    + "trans_type TEXT CHECK(trans_type IN ('Receipt', 'Payment')), "
                    + "amount DECIMAL(10,2) DEFAULT 0.00, "
                    + "pay_mode TEXT CHECK(pay_mode IN ('Cash', 'UPI', 'Bank', 'Card')), "
                    + "remarks VARCHAR(255), "
                    + "FOREIGN KEY (lab_no) REFERENCES patient_entry(lab_no), "
                    + "FOREIGN KEY (doctor_id) REFERENCES doctor_master(doctor_id))");

            // 10. Test Package
            stmt.execute("CREATE TABLE IF NOT EXISTS test_package ("
                    + "code INTEGER PRIMARY KEY AUTOINCREMENT, "
                    + "title VARCHAR(150) NOT NULL UNIQUE, "
                    + "package_rate DECIMAL(10,2) DEFAULT 0.00, "
                    + "is_active TINYINT(1) DEFAULT 1)");

            // 11. Test Package Details (Depends on test_package, test_master)
            stmt.execute("CREATE TABLE IF NOT EXISTS test_package_details ("
                    + "code INTEGER PRIMARY KEY AUTOINCREMENT, "
                    + "package_code INT, "
                    + "test_master_id INT, "
                    + "FOREIGN KEY (package_code) REFERENCES test_package(code) ON DELETE CASCADE, "
                    + "FOREIGN KEY (test_master_id) REFERENCES test_master(test_id))");

            // 12. Lab Profile
            stmt.execute("CREATE TABLE IF NOT EXISTS lab_profile ("
                    + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                    + "lab_name varchar(300) NOT NULL, "
                    + "address varchar(300) NOT NULL, "
                    + "city varchar(60) NOT NULL, "
                    + "state varchar(60) NOT NULL, "
                    + "mobile1 varchar(15) NOT NULL, "
                    + "mobile2 varchar(15) NOT NULL, "
                    + "email varchar(100) NOT NULL, "
                    + "owner_name varchar(100) NOT NULL, "
                    + "user_name varchar(30) NOT NULL, "
                    + "password varchar(30) NOT NULL, "
                    + "is_trial_used INTEGER DEFAULT 0)");

            // 13. Software License
            stmt.execute("CREATE TABLE IF NOT EXISTS software_license ("
                    + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                    + "license_key TEXT NOT NULL, "
                    + "plan_type TEXT NOT NULL, "
                    + "activation_date DATE NOT NULL, "
                    + "expiry_date DATE NOT NULL, "
                    + "last_recorded_date DATE NOT NULL)");

            // 14. Used License
            stmt.execute("CREATE TABLE IF NOT EXISTS used_license ("
                    + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                    + "license_key VARCHAR(100) UNIQUE NOT NULL)");



        } catch (Exception e) {
            System.err.println("Table banane mein error aayi: " + e.getMessage());
            e.printStackTrace();
        }
    }
public static void  closeConnection(ResultSet resultSet,PreparedStatement preparedStatement,Connection connection) throws DAOException
{
    try
    {
    if(resultSet!=null) resultSet.close();
    if(preparedStatement!=null) preparedStatement.close();
    if(connection!=null) connection.close();
    }catch(SQLException sqlException)
    {
        throw new DAOException(sqlException.getMessage());
    }
}
}