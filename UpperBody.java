package U9Lab;

public class UpperBody extends Workout{
    private String primaryChestMuscle;
    private String secondaryChestMuscle;

    public UpperBody(int caloriesBurned, String N, int setz, String pM, String Sm, int r) {
        super(caloriesBurned, N, setz, r);
        primaryChestMuscle = pM;
        secondaryChestMuscle = Sm;
    }

    public String getPrimaryMuscle() {
        return primaryChestMuscle;
    }

    public void setPrimaryMuscle(String primaryMuscle) {
        this.primaryChestMuscle = primaryMuscle;
    }

    public String getSecondaryMuscle() {
        return secondaryChestMuscle;
    }

    public void setSecondaryMuscle(String secondaryMuscle) {
        this.secondaryChestMuscle = secondaryMuscle;
    }



    public String toString() {
        return super.getName() + " has completed a workout and hit " + primaryChestMuscle +" and "+ secondaryChestMuscle;
    }

}
