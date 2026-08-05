package U9Lab;

public class PullUps extends UpperBody {
    private boolean closeGrip;
    public PullUps(String N, int setz, String pM, String Sm, int r, boolean cG) {
        super(r, N, setz, pM, Sm, r);
        closeGrip = cG;


    }

    public String toString() {
        String skibidiString = "";
        if(closeGrip){
            skibidiString += " has done close grip pull-ups ";
        }
        else{
            skibidiString += " has done wide grip pull-ups ";
        }
        return super.getName() + skibidiString + "for " + super.getSets() + " with " + super.getReps() + " reps in each set and hit " + super.getPrimaryMuscle() + " and " + super.getSecondaryMuscle();
    }
}

