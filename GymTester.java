package U9Lab;

public class GymTester {
    public static void main(String[] args) {
        Workout p1 = new LowerBody(20, "waloon", 3, "Hamstring", "Glutes", 1);
        Workout p2 = new Squats(50, "waloon", 3, 135, 1);
        System.out.println(p1);
        System.out.println(p2);
    }
}
