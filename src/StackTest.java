
/* StackTest.java - This class serves as the JUnit test class for the ArrayListStack class. It uses JUnit to test the different methods in the ArrayListStack class
 *
 * Test - Imports the JUnit test declaration for testing purposes.
 * Assertions - Imports the assertions to help with testing.
 * EmptyStackException - imports the exception to allow for testing the throwing of exceptions in ArrayListStack
 */



import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.EmptyStackException;


public class StackTest {
    //creating the arraylist to use in tests. Can call to create new arraylists using this 'template'
    private ArrayListStack<Integer> newStack; //implements the arraylist as an Integer type

    @Test
    public void testEmpty() {
        newStack = new ArrayListStack<Integer>(); //creates new empty stack

        assertTrue(newStack.empty(), "Stack is not empty, check to make sure that the stack is empty.");
    }

    @Test
    public void testPushAndNotEmpty() {
        newStack = new ArrayListStack<Integer>(); //creates new empty stack

        newStack.push(1); //adds a new value to the stack, with a value of 1, meaning it is no longer empty

        assertFalse(newStack.empty(), "Stack is not empty. There is a value inside of the stack."); //when tested for empty, it should return false because there is a value in the stack
    }

    @Test
    public void testPushAndPeekOnce() {
        newStack = new ArrayListStack<Integer>(); //creates new empty stack

        newStack.push(1); //adds 1 as the first item to the stack
        newStack.push(2); //adds 2 on top of 1 as the second item to the stack
        newStack.push(3); //adds 3 as the LAST item to the stack. Should be accessed first

        assertEquals(3, newStack.peek(), "Expected value at the top of the stack does not match the returned value at the top of the stack."); //when peeking at the top of the stack, it should return 3, the last item added
        assertEquals(3, newStack.peek(), "Expected value at the top of the stack does not match the returned value at the top of the stack."); //peeking the stack again to ensure that the previous peek didn't remove 3 from the stack
    }

    @Test
    public void testPushAndPeekMany() {
        newStack = new ArrayListStack<Integer>(); //creates new empty stack

        newStack.push(1); //adds 1 as the first item to the stack, should be accessed next peek
        assertEquals(1, newStack.peek(), "Expected value at the top of the stack does not match the returned value when peeking the stack.");

        newStack.push(2); //adds 2 as the second item to the stack, should be accessed next peek
        assertEquals(2, newStack.peek(), "Expected value at the top of the stack does not match the returned value when peeking the stack.");

        newStack.push(3); //adds 3 as the last item to the stack, should be accessed in the next peek
        assertEquals(3, newStack.peek(), "Expected value at the top of the stack does not match the returned value when peeking the stack.");
    }

    @Test
    public void testPeekError() {
        newStack = new ArrayListStack<Integer>(); //creates new empty stack

        try{
            newStack.peek(); //tries peeking at the empty stack

            fail("EmptyStackException was not thrown, peek() on an empty stack should throw the exception."); //Had to look at the Assertion documentation and StackTest example code for this,
            //This asserts that the test has failed IF the code reaches it. If the exception is thrown, it will progress to the catch before it can be asserted.
        } catch (EmptyStackException ese){
            int temp;
            temp = 1;

            assertEquals(1,temp); //assertion to return true. If it progresses to the catch, it means the exception was thrown.
        }
    }

    @Test
    public void testPopOnce() {
        newStack = new ArrayListStack<Integer>(); //creates new empty stack

        newStack.push(1); //adds 1 as the first item to the stack, should be removed when popped

        assertEquals(1, newStack.pop(), "Expected and returned values do not match. Check to see if the pop method works properly, or if the value being pushed is incorrect.");
        assertTrue(newStack.empty(), "Stack is not empty, check to make sure that the stack is empty."); //checks to make sure stack is empty
    }

    @Test
    public void testPopMany() {
        newStack = new ArrayListStack<Integer>(); //creates new empty stack

        newStack.push(1); //adds 1 as the first item to the stack, should be removed last
        newStack.push(2); //adds 2 as the second item to the stack, should be removed second
        newStack.push(3); //adds 3 as the last item to the stack, should be removed first

        assertEquals(3, newStack.pop(), "Expected and returned values do not match. Check to see if the pop method works properly, or if the value being pushed is incorrect."); //removes top item, being 3, progressing to 2, which is now new top item
        assertEquals(2, newStack.pop(), "Expected and returned values do not match. Check to see if the pop method works properly, or if the value being pushed is incorrect."); //removes 2, progresses to 1
        assertEquals(1, newStack.pop(), "Expected and returned values do not match. Check to see if the pop method works properly, or if the value being pushed is incorrect."); //removes 1
    }

    @Test
    public void testPopError() {
        newStack = new ArrayListStack<Integer>(); //creates new empty stack

        try{
            newStack.pop();
            fail("EmptyStackException not thrown, stack is not empty or there is an issue with the pop() method.");
        } catch (EmptyStackException ese) {
            int temp;
            temp = 1;

            assertEquals(1,temp); //assertion to return true. If it progresses to the catch, it means the exception was thrown.
        }
    }
}