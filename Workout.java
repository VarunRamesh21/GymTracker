package U9Lab;

public class Workout {
    private String name;
    private int CaloriesBurned;
    private int sets;
    private int reps;


    public Workout(int caloriesBurned, String N, int setz, int r) {
        CaloriesBurned = caloriesBurned;
        name = N;
        sets= setz;
        reps = r;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCaloriesBurned() {
        return CaloriesBurned;
    }

    public void setCaloriesBurned(int caloriesBurned) {
        CaloriesBurned = caloriesBurned;
    }

    public int getSets() {
        return sets;
    }

    public void setSets(int sets) {
        this.sets = sets;
    }

    public int getReps() {
        return reps;
    }

    public void setReps(int reps) {
        this.reps = reps;
    }

    public  String toString(){
       return name + " has completed a workout.";
    }
}
