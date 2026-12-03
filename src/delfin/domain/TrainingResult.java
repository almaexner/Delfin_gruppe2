package delfin.domain;

import java.time.LocalDate;

public class TrainingResult extends Result {


    public TrainingResult(Disciplin disciplin, ResultTime resultTime, LocalDate resultDate, ResultType resultType){
        super(disciplin, resultTime, resultDate, resultType);
    }

//    @Override
//    public String toString(){
//        return "Tid: " + getResultTime() + "\n"
//                + "Disciplin: " + getDisciplin() + "\n"
//                + "Dato: " + getResultDate();
//    }

}

