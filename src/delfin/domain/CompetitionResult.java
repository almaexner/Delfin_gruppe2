package delfin.domain;

import java.time.LocalDate;

public class CompetitionResult extends Result {
    private final int placement;

    public CompetitionResult(Disciplin disciplin, ResultTime resultTime, LocalDate resultDate, ResultType resultType, int placement){
        super(disciplin, resultTime, resultDate, resultType);
        this.placement = placement;
    }

    public int getPlacement(){
        return placement;
    }
//    @Override
//    public String toString(){
//        return getResultTime() + "\n"
//                + "delfin.domain.Disciplin: " + getDisciplin() + "\n"
//                + "Dato: " + getResultDate() + "\n"
//                + "Placering: " + getPlacement();
//    }
}
