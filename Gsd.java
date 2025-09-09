import java.util.Scanner;

public class ArrayDSA {
    static int[] arr = new int[100];
    static int size = 0;

    // Insert element at the end
    public static void insert(int value) {
        arr[size] = value;
        size++;
        System.out.println(value + " inserted.");
    }

    // Delete an element by value
    public static void delete(int value) {
        int index = -1;
        for(int i = 0; i < size; i++) {
            if(arr[i] == value) {
                index = i;
                break;
            }
        }
        
        if(index == -1) {
            System.out.println("Element not found.");
            return;
        }
        
        for(int i = index; i < size - 1; i++) {
            arr[i] = arr[i + 1];
        }
        
        size--;
        System.out.println(value + " deleted.");
    }

    // Search for an element
    public static void search(int value) {
        for(int i = 0; i < size; i++) {
            if(arr[i] == value) {
                System.out.println(value + " found at index " + i);
                return;
            }
        }
        System.out.println(value + " not found.");
    }

    // Display all elements
    public static void display() {
        if(size == 0) {
            System.out.println("Array is empty.");
            return;
        }
        
        System.out.print("Elements: ");
        for(int i = 0; i < size; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    // Main method
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        while(true) {
            System.out.println("\n1. Insert\n2. Delete\n3. Search\n4. Display\n5. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            
            switch(choice) {
                case 1:
                    System.out.print("Enter value to insert: ");
                    int valueToInsert = sc.nextInt();
                    insert(valueToInsert);
                    break;
                case 2:
                    System.out.print("Enter value to delete: ");
                    int valueToDelete = sc.nextInt();
                    delete(valueToDelete);
                    break;
                case 3:
                    System.out.print("Enter value to search: ");
                    int valueToSearch = sc.nextInt();
                    search(valueToSearch);
                    break;
                case 4:
                    display();
                    break;
                case 5:
                    System.out.println("Exiting...");
                    sc.close();
                    System.exit(0);
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
