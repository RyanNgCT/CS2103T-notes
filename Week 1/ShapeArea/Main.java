public class Main {
    //TODO add your methods here
    private static Shape[] sList = new Shape[100];
    private static int shapeCount = 0;

    public static void addShape(Shape s){
        sList[shapeCount] = s;
        shapeCount++;
    }

    public static void printAreas() {
        for (Shape s : sList) {
            // there exists null objects in the list because not all have been filled yet
            if (s != null) {
                System.out.println(s.area());
            }
        }
    }

    public static void main(String[] args) {
        addShape(new Circle(5));
        addShape(new Rectangle(3, 4));
        addShape(new Circle(10));
        printAreas();
        addShape(new Rectangle(4, 4));
        printAreas();
    }
}