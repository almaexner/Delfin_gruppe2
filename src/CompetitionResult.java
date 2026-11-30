import java.time.LocalDate;

public class CompetitionResult extends Result{
    private final int placement;

    public CompetitionResult(Disciplin disciplin, ResultTime resultTime, LocalDate resultDate, int placement){
        super(disciplin, resultTime, resultDate);
        this.placement = placement;
    }

    public int getPlacement(){
        return placement;
    }
    @Override
    public String toString(){
        return "Tid: " + this.resultTime + " " + this.placement + "\n"
                + "Disciplin: " + this.disciplin + "\n"
                + "Dato: " + this.resultDate;
    }
}
