package delfin.domain;

import java.time.LocalDate;

public abstract class Result {
    private final Disciplin disciplin;
    private final ResultTime resultTime;
    private final LocalDate resultDate;
    private ResultType resultType;

    protected Result(Disciplin disciplin, ResultTime resultTime, LocalDate resultDate, ResultType resultType) {
        this.disciplin = disciplin;
        this.resultTime = resultTime;
        this.resultDate = resultDate;
        this.resultType = resultType;
    }
    public Disciplin getDisciplin(){
        return disciplin;
    }
    public ResultTime getResultTime(){
        return resultTime;
    }
    public LocalDate getResultDate(){
        return resultDate;
    }

    public ResultType getResultType() {
        return resultType;
    }

    @Override
    public String toString(){
        return "Resultattype: " + this.resultType + "\n"
                + "Tid: " + this.resultTime + "\n"
                + "Disciplin: " + this.disciplin + "\n"
                + "Dato: " + this.resultDate;
    }
}
