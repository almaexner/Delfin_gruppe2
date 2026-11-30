import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class CompetetiveSwimmer extends Member {
    private List<Disciplin> disciplins = new ArrayList<>();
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

    public void setResults(List<Result> results){
        this.results = results;
    }

    public List<Result> getResults() {
        return results;
    }

//    public ResultTime getBestResultTime(Disciplin disciplin, int userChoice){
//        ResultTime bestTime = null;
//
//        for (Result result : results) {
//            if (result.getDisciplin() == disciplin){
//                if (bestTime == null) {
//                    bestTime = result.getResultTime();
//                } else if (result.getResultTime().convertToMilliseconds() < bestTime.convertToMilliseconds()) {
//                    bestTime = result.getResultTime();
//                }
//            }
//        }
//        return bestTime;
//    }
    public ResultTime getBestTrainingTime(Disciplin disciplin) {
        ResultTime bestTime = null;

        for (Result trainingResult : results) {
            if (trainingResult instanceof TrainingResult)
                if (trainingResult.getDisciplin() == disciplin) {
                    if (bestTime == null) {
                        bestTime = trainingResult.getResultTime();
                    } else if (trainingResult.getResultTime().convertToMilliseconds() < bestTime.convertToMilliseconds()) {
                        bestTime = trainingResult.getResultTime();
                    }
                }
        }
        return bestTime;
    }

    public ResultTime getBestCompetitionTime(Disciplin disciplin) {
        ResultTime bestTime = null;

        for (Result competitionResult : results) {
            if (competitionResult instanceof CompetitionResult)
                if (competitionResult.getDisciplin() == disciplin) {
                if (bestTime == null) {
                        bestTime = competitionResult.getResultTime();
                    } else if (competitionResult.getResultTime().convertToMilliseconds() < bestTime.convertToMilliseconds()) {
                        bestTime = competitionResult.getResultTime();
                    }
            }
        }
        return bestTime;
    }


    @Override
    public String toString() {
        return "Navn: " + getName() + " (ID: " + getMemberId() + ")\n" + "Disciplin(er): " + getDisciplins();
    }
}
