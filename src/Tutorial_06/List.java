package Tutorial_06;

public class List {
    private static int[] els;
    private static int size;

    public List() {
        els = new int[0];
        size = 0;
    }

    public static void add(int value) {
        int[] newEls = new int[size + 1];
        for(int i = 0; i < size; i++){
            newEls[i] = els[i];
        }
        newEls[size] = value;
        els = newEls;
        size++;
    }

    public static int get(int index) {
        if(index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Invalid index: " + index);
        }
        return els[index];
    }

    public static void remove(int index) {
        if(index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Invalid index: " + index);
        }
        int[] newEls = new int[size - 1];
        for (int i = 0, j = 0; i < size; i++) {
            if(i != index) {
                newEls[j++] = els[i];
            }
        }
        els = newEls;
        size--;
    }

    public int getSize() {
        return size;
    }

    public static void printList() {
        for(int i = 0; i < size; i++) {
            System.out.print(els[i] + " ");
        }
        System.out.println();
    }
}
