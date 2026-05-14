package sit707_week6;

public class LoginValidator {

    public boolean isValidStudentId(String studentId) {

        if (studentId == null || studentId.isEmpty()) {
            return false;
        }

        return studentId.matches("\\d{9}");
    }

    public boolean isValidPassword(String password) {

        if (password == null || password.isEmpty()) {
            return false;
        }

        if (password.length() < 8) {
            return false;
        }

        boolean hasUppercase = false;
        boolean hasLowercase = false;
        boolean hasDigit = false;
        boolean hasSpecialCharacter = false;

        for (char ch : password.toCharArray()) {

            if (Character.isUpperCase(ch)) {
                hasUppercase = true;
            } else if (Character.isLowerCase(ch)) {
                hasLowercase = true;
            } else if (Character.isDigit(ch)) {
                hasDigit = true;
            } else {
                hasSpecialCharacter = true;
            }
        }

        return hasUppercase && hasLowercase && hasDigit && hasSpecialCharacter;
    }

    public boolean canLogin(String studentId, String password) {

        return isValidStudentId(studentId) && isValidPassword(password);
    }
}