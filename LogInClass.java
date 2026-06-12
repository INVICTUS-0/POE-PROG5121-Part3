/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prog5121.poeregisterationandloginfeature;

/**
 *
 * @author User
 */
public class LogInClass {
    
    String saveUsername = "";
    String savePassword = "";
    String phoneNumber = "";
    String userFirstName = "";
    String userLastName = "";
    
    //Method to check if the username is correctly formatted
     // Method to check if the username is correctly formatted
    public static Boolean checkUserName(String username) {
        if (username.length() >= 2 && username.length() <= 5 && username.contains("_")) {
            System.out.println("Username successfully captured");
            return true;
        } else {
            System.out.println("Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length.");
            return false;
        }
    }
    
     // Method for checking password complexity
    public static Boolean checkPasswordComplexity(String password) {
        String digits = "0123456789";
        String upperChars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String specialChars = "~!@#$%^&*()__+-=?/><.,";

        if (password.length() < 8) {
            System.out.println("Password is not correctly formatted; please ensure that your password contains at least 8 characters, a capital letter, a number, and a special character.");
            return false;
        }

        Boolean hasDigit = false;
        for (int i = 0; i < digits.length(); i++) {
            if (password.contains(String.valueOf(digits.charAt(i)))) {
                hasDigit = true;
                break;
            }
        }

        Boolean hasUpperCase = false;
        for (int i = 0; i < upperChars.length(); i++) {
            if (password.contains(String.valueOf(upperChars.charAt(i)))) {
                hasUpperCase = true;
                break;
            }
        }

        Boolean hasSpecial = false;
        for (int i = 0; i < specialChars.length(); i++) {
            if (password.contains(String.valueOf(specialChars.charAt(i)))) {
                hasSpecial = true;
                break;
            }
        }

        if (hasDigit && hasUpperCase && hasSpecial) {
            System.out.println("Password successfully captured");
            return true;
        } else {
            System.out.println("Password is not correctly formatted; please ensure that your password contains at least 8 characters, a capital letter, a number, and a special character.");
            return false;
        }
    }    
    
     // Method for checking if cell phone number is correctly formatted
    public static Boolean checkCellPhoneNumber(String cellNumber) {
        if (cellNumber.startsWith("27") && cellNumber.matches("\\d{11}")) {
            System.out.println("Cell phone number successfully added.");
            return true;
        } else {
            System.out.println("Cell phone number incorrectly formatted or does not contain international code.");
            return false;
        }
    }
    
    // Method for registering user — now accepts firstName and lastName
    public String registerUser(String username, String password, String cellNumber, String firstName, String lastName) {
        if (checkUserName(username) && checkPasswordComplexity(password) && checkCellPhoneNumber(cellNumber)) {
            saveUsername = username;
            savePassword = password;
            phoneNumber = cellNumber;
            userFirstName = firstName;
            userLastName = lastName;
            return "\nRegistration successful.";
        }

        return "\nRegistration failed. Please check your details and try again.";
    }
    
    public Boolean loginUser(String loginUsername, String loginPassword) {
        if (saveUsername.equals(loginUsername) && savePassword.equals(loginPassword)) {
            System.out.println(returnLoginStatus(true));
            return true;
        }

        System.out.println(returnLoginStatus(false));
        return false;
    }
    
    public String returnLoginStatus(Boolean loginSuccessful) {
        if (!loginSuccessful) {
            return "Username or password incorrect, please try again.";
        }

        String formattedFirst = userFirstName.substring(0, 1).toUpperCase() + userFirstName.substring(1).toLowerCase();
        String formattedLast = userLastName.substring(0, 1).toUpperCase() + userLastName.substring(1).toLowerCase();

        return "\nWelcome " + formattedFirst + " " + formattedLast + ", it is great to see you again.";
    }
}
