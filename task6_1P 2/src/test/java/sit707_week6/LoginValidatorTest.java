package sit707_week6;

import org.junit.Assert;
import org.junit.Test;

public class LoginValidatorTest {

    @Test
    public void testStudentIdentity() {
        String studentId = "225188544";
        Assert.assertNotNull("Student ID is null", studentId);
    }

    @Test
    public void testStudentName() {
        String studentName = "Tushar Sharma";
        Assert.assertNotNull("Student name is null", studentName);
    }

    @Test
    public void testValidLoginRightCase() {
        LoginValidator validator = new LoginValidator();

        boolean result = validator.canLogin("123456789", "Password1!");

        Assert.assertTrue(result);
    }

    @Test
    public void testInvalidStudentIdBoundaryEightDigits() {
        LoginValidator validator = new LoginValidator();

        boolean result = validator.canLogin("12345678", "Password1!");

        Assert.assertFalse(result);
    }

    @Test
    public void testValidStudentIdBoundaryNineDigits() {
        LoginValidator validator = new LoginValidator();

        boolean result = validator.canLogin("123456789", "Password1!");

        Assert.assertTrue(result);
    }

    @Test
    public void testInvalidStudentIdWithLetters() {
        LoginValidator validator = new LoginValidator();

        boolean result = validator.canLogin("12345abcd", "Password1!");

        Assert.assertFalse(result);
    }

    @Test
    public void testNullStudentIdErrorCondition() {
        LoginValidator validator = new LoginValidator();

        boolean result = validator.canLogin(null, "Password1!");

        Assert.assertFalse(result);
    }

    @Test
    public void testEmptyStudentIdErrorCondition() {
        LoginValidator validator = new LoginValidator();

        boolean result = validator.canLogin("", "Password1!");

        Assert.assertFalse(result);
    }

    @Test
    public void testShortPasswordBoundary() {
        LoginValidator validator = new LoginValidator();

        boolean result = validator.canLogin("123456789", "Pass1!");

        Assert.assertFalse(result);
    }

    @Test
    public void testValidPasswordMinimumBoundary() {
        LoginValidator validator = new LoginValidator();

        boolean result = validator.canLogin("123456789", "Pass123!");

        Assert.assertTrue(result);
    }

    @Test
    public void testNullPasswordErrorCondition() {
        LoginValidator validator = new LoginValidator();

        boolean result = validator.canLogin("123456789", null);

        Assert.assertFalse(result);
    }

    @Test
    public void testEmptyPasswordErrorCondition() {
        LoginValidator validator = new LoginValidator();

        boolean result = validator.canLogin("123456789", "");

        Assert.assertFalse(result);
    }

    @Test
    public void testPasswordWithoutDigitShouldFail() {
        LoginValidator validator = new LoginValidator();

        boolean result = validator.canLogin("123456789", "Password!");

        Assert.assertFalse(result);
    }

    @Test
    public void testPasswordWithoutUppercaseShouldFail() {
        LoginValidator validator = new LoginValidator();

        boolean result = validator.canLogin("123456789", "password1!");

        Assert.assertFalse(result);
    }

    @Test
    public void testPasswordWithoutLowercaseShouldFail() {
        LoginValidator validator = new LoginValidator();

        boolean result = validator.canLogin("123456789", "PASSWORD1!");

        Assert.assertFalse(result);
    }

    @Test
    public void testPasswordWithoutSpecialCharacterShouldFail() {
        LoginValidator validator = new LoginValidator();

        boolean result = validator.canLogin("123456789", "Password1");

        Assert.assertFalse(result);
    }
}