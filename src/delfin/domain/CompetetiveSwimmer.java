package delfin.domain;

import java.time.LocalDate;
import java.util.*;

public class CompetetiveSwimmer extends Member {
    private List<Disciplin> disciplins = new ArrayList<>();
    private List<CompetitionResult> competitionResults = new ArrayList<>();
    private List<TrainingResult> trainingResults = new ArrayList<>();
    private List<Result> results = new ArrayList<>();

    public CompetetiveSwimmer(String name, int memberId, LocalDate dateOfBirth, MembershipType membershipType, SwimmerAgeType swimmerAgeType) {
        super(name, memberId, dateOfBirth, membershipType, swimmerAgeType);
    }

    public boolean addDisciplin(Disciplin disciplin) {
        if (disciplins.contains(disciplin)) {
            return false;
        }
        disciplins.add(disciplin);
        return true;
    }

    public List<Disciplin> getDisciplins() {
        return disciplins;
    }

//    public void setDisciplinResults(List<delfin.domain.TrainingResult> trainingResults) {
//        this.trainingResults = trainingResults;
//    }
//
//    public void setCompetitionResults(List<delfin.domain.CompetitionResult> competitionResults) {
//        this.competitionResults = competitionResults;
//    }
//
//    public List<delfin.domain.CompetitionResult> getCompetitionResults() {
//        return competitionResults;
//    }
//
//    public List<delfin.domain.TrainingResult> getDisciplinResults() {
//        return trainingResults;
//    }

    public List<Result> getResults() {
        return results;
    }
    public void setResults(List<Result> results){
        this.results = results;
    }

    public ResultTime getBestTrainingTime(Disciplin disciplin) {
        ResultTime bestTime = null;

        for (Result result : results) {
            if (result.getDisciplin() == disciplin) {
                if (bestTime == null) {
                    bestTime = result.getResultTime();
                } else if (result.getResultTime().convertToMilliseconds() < bestTime.convertToMilliseconds()) {
                    bestTime = result.getResultTime();
                }
            }
        }
        return bestTime;
    }

    public ResultTime getBestCompetitionTime(Disciplin disciplin) {
        ResultTime bestTime = null;

        for (Result result : results) {
            if (result.getDisciplin() == disciplin) {
                if (bestTime == null) {
                    bestTime = result.getResultTime();
                } else if (result.getResultTime().convertToMilliseconds() < bestTime.convertToMilliseconds()) {
                    bestTime = result.getResultTime();
                }
            }
        }
        return bestTime;
    }


    @Override
    public String toString() {
        return "Navn: " + getName() + " (ID: " + getMemberId() + ")\n" + "delfin.domain.Disciplin(er): " + getDisciplins();
    }
}
