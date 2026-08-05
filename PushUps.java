package U9Lab;

public class PushUps extends UpperBody {
    private Boolean Incline;

    public PushUps(int caloriesBurned, String N, int setz, String pM, String Sm, Boolean incline,int r) {
        super(caloriesBurned, N, setz, pM, Sm,r);
        Incline = incline;
    }

    public Boolean getIncline() {
        return Incline;
    }

    public void setIncline(Boolean incline) {
        Incline = incline;
    }

    public String toString() {


        if(Incline){
            return "Incline Pushups";
        }
        else {
            return "Decline Pushups";
        }
        }
    }

