package donemProjesi;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class Testing {
    private Exercise exercise;

    @BeforeEach
    public void setUp() {
        exercise = new Exercise();
        exercise.setA(10);
        exercise.setB(10);
        exercise.setN(10);
    }

    @Test
    public void testGetQuestion() {
        String question = exercise.getQuestion();
        Assertions.assertNotNull(question);
        Assertions.assertTrue(question.matches("\\d+x\\d+ = \\?"));
    }

    @Test
    public void testGetAnswer() {
        int answer = exercise.getAnswer();
        Assertions.assertEquals(exercise.getCurrentA() * exercise.getCurrentB(), answer);
    }
    
    
    @Test
    public void testGetUsername() {
        String expectedUsername = "aaa";
        User user = new User(expectedUsername, "123", UserType.CHILD);
        String actualUsername = user.getUsername();
        Assertions.assertEquals(expectedUsername, actualUsername);
    }

    @Test
    public void testSetUsername() {
        String newUsername = "aaaa";
        User user = new User("aaa", "123", UserType.CHILD);
        user.setUsername(newUsername);
        String actualUsername = user.getUsername();
        Assertions.assertEquals(newUsername, actualUsername);
    }

    @Test
    public void testGetPassword() {
        String expectedPassword = "123";
        User user = new User("aaa", expectedPassword, UserType.CHILD);
        String actualPassword = user.getPassword();
        Assertions.assertEquals(expectedPassword, actualPassword);
    }

    @Test
    public void testSetPassword() {
        String newPassword = "1234";
        User user = new User("aaa", "123", UserType.CHILD);
        user.setPassword(newPassword);
        String actualPassword = user.getPassword();
        Assertions.assertEquals(newPassword, actualPassword);
    }

    @Test
    public void testGetUserType() {
        UserType expectedUserType = UserType.CHILD;
        User user = new User("aaa", "123", expectedUserType);
        UserType actualUserType = user.getUserType();
        Assertions.assertEquals(expectedUserType, actualUserType);
    }

    @Test
    public void testCreateMultipleParentUsers() {
        // Attempt to create multiple parent users and check if exception is thrown
        
        // Create the first parent user
        User firstParentUser = new User("parent1", "password1", UserType.PARENT);
        
        // Attempt to create a second parent user
        Assertions.assertThrows(IllegalStateException.class, () -> {
            User secondParentUser = new User("parent2", "password2", UserType.PARENT);
        });
    }
    }
    
