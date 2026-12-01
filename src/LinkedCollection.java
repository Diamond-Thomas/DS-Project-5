public class LinkedCollection<T> implements CollectionInterface<T> {
    private LLNode<T> head;
    private int numElements;
    private LLNode<T> location;
    private LLNode<T> previous;

    @Override
    public boolean add(T element) {
        LLNode<T> newNode = new LLNode<>(element);
        newNode.link = head;
        head = newNode;
        numElements++;
        return true;
    }

    public boolean find(T target){
        location = head;
        previous = null;

        while (location != null) {
            if (location.info.equals(target)) {
                return true;
            }

            previous = location;
            location = location.link;
        }
        return false;
    }

    @Override
    public T get(T element) {
        if (find(element)) {
            return location.info;
        }
        return null;
    }

    @Override
    public boolean contains(T element) {
        return get(element) != null;
    }

    @Override
    public boolean remove(T element) {

        if (!find(element)) {
            return false;
        }

        if (location == head) {
            head = head.link;
        }
        else {
            previous.link = location.link;
        }
        numElements--;
        return true;
    }

    @Override
    public boolean isFull() {
        return false;
    }

    @Override
    public boolean isEmpty() {
        return numElements == 0;
    }

    @Override
    public int size() {
        return numElements;
    }
}
