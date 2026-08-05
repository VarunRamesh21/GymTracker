package U9Lab;

public class Squats extends LowerBody {
    private int weight;

    public Squats(int caloriesBurned, String N, int setz, int w, int r) {
        super(caloriesBurned, N, setz, "Quadriceps", "Hamstrings", r);
        weight = w;
    }

    public int getWeight() {
        return weight;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }


    public String toString() {
        return super.getName() + " did squats with " + weight + " for " + super.getSets()+ " sets " + "and hit " + super.getPrimaryMuscle() + " and " +super.getSecondaryMuscle();
    }
}
