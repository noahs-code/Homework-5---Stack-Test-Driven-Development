
/* ArrayListStack.java - This class serves as the implementation of the abstract class StackInterface. It assigns operations to the methods and overrides them to be used when called upon.
 *
 * ArrayList - Used as a method of storing data for the stack.
 * EmptyStackException - If a method call returns an empty stack, this will be thrown.
 */

import java.util.ArrayList;
import java.util.EmptyStackException;

public class ArrayListStack<T> implements StackInterface<T> {
    //INSTANCE VARIABLES
    public ArrayList<T> newStack;

    //Constructor
    /* ArrayListStack - Acts as a new constructor for empty ArrayLists if needed.
     *
     */
    public ArrayListStack() {
        newStack = new ArrayList<>();
    }

    /* empty - Acts as a way of checking if an arrayliststack is empty by using the isEmpty method.
    *
     */
    @Override
    public boolean empty() {
        /*if (newStack.isEmpty() == true){
            return true;
        } else {
            return false;
        }*/
        //Does same thing as below

        return newStack.isEmpty();
    }

    /* peek - checks to see if the stack is empty and throws an exception if true, then finds the most recent item that was added to the stack and returns it without removing it from the stack
     *
     */
    @Override
    public T peek() throws EmptyStackException {
        if (newStack.isEmpty()){
            throw new EmptyStackException();
        } else {
             T objectData;
             int length = newStack.size();
             int stackTopIndex = length - 1;

             objectData = newStack.get(stackTopIndex);
             return objectData;
        }
    }

    /* pop - Similar to peek, checks if the stack is empty and throws an exception if so. If there are items in the stack, it finds the most recent/'top' item and removes it and returns the data of the removed item
     *
     */
    @Override
    public T pop() throws EmptyStackException {
        if (newStack.isEmpty()){
            throw new EmptyStackException();
        } else {
            T objectData;
            int length = newStack.size();
            int stackTopIndex = length - 1;

            objectData = newStack.remove(stackTopIndex);
            return objectData;
        }
    }

    /* push - This method uses the .add() ArrayList method to add items to the stack. Returns the value of the item added when doing so.
     *
     * @param item - Is of the generic type T, so it should be able to work with other generic types
     */
    @Override
    public T push(T item) {
        newStack.add(item);
        return item;
    }
}