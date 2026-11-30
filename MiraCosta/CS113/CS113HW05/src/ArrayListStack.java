
import java.util.ArrayList;
import java.util.EmptyStackException;

/**
 * ArrayListStack : a simple implementation of the StackInterface using an ArrayList.
 */
public class ArrayListStack<E> implements StackInterface<E> {

    ArrayList<E> stack = new ArrayList<E>();

    // Implement StackInterface methods here
    @Override
    public boolean empty() {
        return stack.isEmpty();
    }

    @Override
    public E peek() throws EmptyStackException {
        if(stack.isEmpty()) {
            throw new EmptyStackException();
        }
        return stack.getLast();
    }

    @Override
    public E pop() throws EmptyStackException {
        if(stack.isEmpty()) {
            throw new EmptyStackException();
        }

        E item = stack.getLast();
        stack.remove(item);

        return item;
    }

    @Override
    public E push(E item) {
        stack.add(item);
    	return item;
    }
}
