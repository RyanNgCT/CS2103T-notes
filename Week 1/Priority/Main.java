public class Main {

    // Add your method here
    public enum Priority {
        HIGH,
        MEDIUM,
        LOW
    }

    public static void describe(String text, Priority p){
        switch(p){
        	case HIGH:
        		System.out.println(text + " indicates high priority");
        		break;
        	case MEDIUM:
        		System.out.println(text + " indicates medium priority");
       			break;
      		default:
      			System.out.println(text + " indicates low priority");
    			break;
        }
    }

    public static void main(String[] args) {
        describe("Red", Priority.HIGH);
        describe("Orange", Priority.MEDIUM);
        describe("Blue", Priority.MEDIUM);
        describe("Green", Priority.LOW);
    }
}
