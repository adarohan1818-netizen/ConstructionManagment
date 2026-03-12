import java.util.*;

// Node for Linked List
class Node {
    String stage;
    Node next;

    Node(String stage) {
        this.stage = stage;
        this.next = null;
    }
}

public class ConstructionForRohan {

    Node head;

    // -------- LINKED LIST --------
    void addStage(String stage) {
        Node newNode = new Node(stage);

        if (head == null) {
            head = newNode;
            return;
        }

        Node temp = head;
        while (temp.next != null)
            temp = temp.next;

        temp.next = newNode;
    }

    void displayStages() {
        Node temp = head;

        System.out.println("\nProject Stages:");
        while (temp != null) {
            System.out.println(temp.stage);
            temp = temp.next;
        }
    }

    // -------- SORTING --------
    static void bubbleSort(int arr[]) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {

                if (arr[j] > arr[j + 1]) {

                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // FIXED HERE
        ConstructionForRohan project = new ConstructionForRohan();

        // -------- HASHING (Project Names) --------
        HashMap<Integer, String> projectMap = new HashMap<>();
        projectMap.put(1, "House Construction");
        projectMap.put(2, "Bridge Construction");
        projectMap.put(3, "Road Construction");

        // -------- HASHING (Assigned Contractors) --------
        HashMap<Integer, String> contractorMap = new HashMap<>();
        contractorMap.put(1, "Arjun");
        contractorMap.put(2, "Vikram");
        contractorMap.put(3, "Rahul");

        System.out.println("=== Construction Project Management System ===");
        System.out.println("1. House Construction");
        System.out.println("2. Bridge Construction");
        System.out.println("3. Road Construction");

        System.out.print("\nSelect Project: ");
        int choice = sc.nextInt();

        System.out.println("\nSelected Project: " + projectMap.get(choice));

        // -------- LINKED LIST --------
        project.addStage("Planning");
        project.addStage("Design");
        project.addStage("Construction");
        project.addStage("Inspection");

        project.displayStages();

        // -------- STACK --------
        Stack<Integer> costStack = new Stack<>();

        costStack.push(5000);
        costStack.push(3000);
        costStack.push(2000);

        int totalCost = 0;

        while (!costStack.isEmpty()) {
            totalCost += costStack.pop();
        }

        System.out.println("\nTotal Estimated Cost: " + totalCost);

        // -------- QUEUE --------
        Queue<String> tasks = new LinkedList<>();

        tasks.add("Foundation Work");
        tasks.add("Wall Construction");
        tasks.add("Roof Installation");

        System.out.println("\nScheduled Tasks:");

        while (!tasks.isEmpty()) {
            System.out.println("Executing: " + tasks.poll());
        }

        // -------- PRIORITY QUEUE --------
        PriorityQueue<String> urgentTasks = new PriorityQueue<>();

        urgentTasks.add("Fix Safety Issue");
        urgentTasks.add("Concrete Pouring");
        urgentTasks.add("Electrical Setup");

        System.out.println("\nUrgent Tasks:");

        while (!urgentTasks.isEmpty()) {
            System.out.println("Processing: " + urgentTasks.poll());
        }

        // -------- SORTING --------
        int taskCost[] = {5000, 2000, 8000, 3000};

        bubbleSort(taskCost);

        System.out.println("\nTasks Sorted by Cost:");

        for (int i : taskCost)
            System.out.println(i);

        // -------- ASSIGNED CONTRACTOR --------
        System.out.println("\nAssigned Contractor: " + contractorMap.get(choice));

        sc.close();
    }
}