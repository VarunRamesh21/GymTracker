package U9Lab;

public class LowerBody extends Workout{
    private String primaryLegMuscle;
    private String secondaryLegMuscle;

    public LowerBody(int caloriesBurned, String N, int setz, String pM, String Sm, int r) {
        super(caloriesBurned, N, setz, r);
        primaryLegMuscle = pM;
        secondaryLegMuscle = Sm;
    }

    public String getPrimaryMuscle() {
        return primaryLegMuscle;
    }

    public void setPrimaryMuscle(String primaryMuscle) {
        this.primaryLegMuscle = primaryMuscle;
    }

    public String getSecondaryMuscle() {
        return secondaryLegMuscle;
    }

    public void setSecondaryMuscle(String secondaryMuscle) {
        this.secondaryLegMuscle = secondaryMuscle;
    }



    public String toString() {
        return super.getName() + " has completed a Lower Body workout and hit " + primaryLegMuscle + " and "+ secondaryLegMuscle;
    }
    

}
