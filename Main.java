class Node {
    public String value;
    public Node next;
}

class LinkedListM {

    public Node head;

    // Add element at the beginning
    public void addFirst(String value) {
        Node node = new Node();
        node.value = value;
        node.next = head; // directly set new node to point to current head
        head = node;
    }

    // Delete a node by value
    public String delete(String value) {
        if (head == null) {
            throw new RuntimeException("Item not found");
        }

        // If the first node is the one to delete
        if (head.value.equals(value)) {
            head = head.next;
            return value;
        }

        Node prev = head;
        Node curr = head.next;

        while (curr != null) {
            if (curr.value.equals(value)) {
                prev.next = curr.next;
                return value; // deleted successfully
            }
            prev = curr;      // move prev forward
            curr = curr.next; // move curr forward
        }

        throw new RuntimeException("Item not found");
    }

    // Search for a value
    public String search(String value) {
        if (head == null) {
            throw new RuntimeException("Item not found");
        }

        Node temp = head;
        while (temp != null) {
            if (temp.value.equals(value)) {
                System.out.println("Found: " + temp.value);
                return temp.value;
            }
            temp = temp.next;
        }
        throw new RuntimeException("Item not found");
    }

    // Print all elements
    public void print() {
        if (head == null) {
            throw new RuntimeException("List is empty");
        }

        Node temp = head;
        while (temp != null) {
            System.out.println(temp.value);
            temp = temp.next;
        }
    }

    // Delete first node
    public void deleteFirst() {
        if (head == null) {
            throw new RuntimeException("Item not found");
        }
        head = head.next; // just move head to the next node
    }
}

public class Main {
    public static void main(String... q) {
        LinkedListM link = new LinkedListM();

        link.addFirst("10");
        link.addFirst("20");
        link.addFirst("30");

        System.out.println("Initial list:");
        link.print();

        System.out.println("\nDeleting '20':");
        link.delete("20");
        link.print();

        System.out.println("\nSearching for '30':");
        link.search("30");

        System.out.println("\nDeleting first element:");
        link.deleteFirst();
        link.print();
    }
}
