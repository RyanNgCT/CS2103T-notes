import java.util.ArrayList;

public class Main {
    //TODO: add your methods here
    public static ArrayList<Integer> numList = new ArrayList<Integer>();
    
    public static void addNumber(Integer num) {
        numList.add(Integer.valueOf(num));
        printList();
    }

    public static void removeNumber(Integer num) {
        numList.remove(Integer.valueOf(num));
        printList();
    }

    public static int getTotal() {
        int sum = 0;
        for (Integer i: numList) {
            sum += i;
        }
        return sum;
    }

    public static void printList() {
       System.out.println(numList);
    }

    public static boolean isFound(Integer num) {
        for (Integer i : numList) {
            if (i == num) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        System.out.println("Adding numbers to the list");
        addNumber(3);
        addNumber(8);
        addNumber(24);
        System.out.println("The total is: " + getTotal());
        System.out.println("8 in the list : " + isFound(8) );
        System.out.println("5 in the list : " + isFound(5) );
        removeNumber(8);
        System.out.println("The total is: " + getTotal());
    }
}
