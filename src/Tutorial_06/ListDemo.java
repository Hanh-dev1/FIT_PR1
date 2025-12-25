package Tutorial_06;

public class ListDemo {
    public static void main (String [] args) {
        List list = new List();

        List.add(10);
        List.add(20);
        List.add(30);
        List.add(40);

        System.out.print("List after adding elements: ");
        List.printList();

        System.out.println("Elements at index 2: " + List.get(2));

        List.remove(1);
        System.out.print("List after remove index 1: ");
        List.printList();
        List.add(50);
    }
}
