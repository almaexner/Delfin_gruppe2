package delfin.management;

import delfin.comparators.MemberNameComparator;
import delfin.comparators.ResultComparator;
import delfin.comparators.SwimmerCompetitionTimeComparator;
import delfin.comparators.SwimmerTrainingTimeComparator;
import delfin.domain.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TeamManagement {
    private ClubManagement clubManagement;
    private List<Trainer> trainers = new ArrayList<>();
    private Team juniorTeam = new Team("JuniorTeam", SwimmerAgeType.JUNIOR, null);
    private Team seniorTeam = new Team("SeniorTeam", SwimmerAgeType.SENIOR, null);

    public TeamManagement(ClubManagement clubManagement) {
        this.clubManagement = clubManagement;
    }

    public List<Trainer> getTrainers() {
        return trainers;
    }

    public Team getJuniorTeam() {
        makeTeam();
        return juniorTeam;
    }

    public Team getSeniorTeam() {
        makeTeam();
        return seniorTeam;
    }

    public void addTrainer(Trainer trainer) {
        trainers.add(trainer);
    }

    public void assignResult(CompetetiveSwimmer competetiveSwimmer, Result result) {
        List<Result> results = new ArrayList<>(competetiveSwimmer.getResults());
        results.add(result);
        results.sort(new ResultComparator());
        competetiveSwimmer.setResults(results);
    }

    public ResultTime convertTime(String resultTime) {
        String[] tokens = resultTime.split(":");
        if (tokens.length == 3) {
            int minutes = Integer.parseInt(tokens[0]);
            int seconds = Integer.parseInt(tokens[1]);
            int milliseconds = Integer.parseInt(tokens[2]);

            return new ResultTime(minutes, seconds, milliseconds);
        } else {
            return null;
        }
    }

    public void makeTeam() {
        juniorTeam.getCompetetiveSwimmers().clear();
        seniorTeam.getCompetetiveSwimmers().clear();

        for (CompetetiveSwimmer competetiveSwimmer : clubManagement.getCompetetiveSwimmers()) {
            competetiveSwimmer.setSwimmerAgeType();

            if (competetiveSwimmer.getSwimmerAgeType() == SwimmerAgeType.JUNIOR) {
                juniorTeam.addSwimmerToTeam(competetiveSwimmer);
            } else seniorTeam.addSwimmerToTeam(competetiveSwimmer);
        }

        juniorTeam.sortSwimmers();
        seniorTeam.sortSwimmers();
    }

    public List<CompetetiveSwimmer> getTopSwimmers(Team team, Disciplin disciplin, int numberOfSwimmers, ResultType resultType) {
        List<CompetetiveSwimmer> topSwimmers = new ArrayList<>();
        List<CompetetiveSwimmer> competetiveSwimmers = new ArrayList<>();
        for (CompetetiveSwimmer competetiveSwimmer : team.getCompetetiveSwimmers()) {
            if (ResultType.TRAINING == resultType) {
                if (competetiveSwimmer.getBestTrainingTime(disciplin) != null) {
                    competetiveSwimmers.add(competetiveSwimmer);
                    IO.println("shit");
                }
            } else if ((ResultType.COMPETETIVE) == resultType) {
                if (competetiveSwimmer.getBestCompetitionTime(disciplin) != null) {
                    competetiveSwimmers.add(competetiveSwimmer);
                    IO.println("fuck");
                }
            }
        }
        if (resultType == ResultType.TRAINING) {
            competetiveSwimmers.sort(new SwimmerTrainingTimeComparator(disciplin));
            IO.println("lort");
        } else if (resultType == ResultType.COMPETETIVE) {
            competetiveSwimmers.sort(new SwimmerCompetitionTimeComparator(disciplin));
            IO.println("pis");
        }
        for (int i = 0; i < numberOfSwimmers && i < competetiveSwimmers.size(); i++)
            topSwimmers.add(competetiveSwimmers.get(i));
        IO.println(topSwimmers.size());
        return topSwimmers;
    }

    public boolean assignTrainerToTeam(int trainerId, Team team) {
        if (team == null) {
            return false;
        }
        for (Trainer trainer : trainers) {
            if (trainer.getTrainerId() == trainerId) {
                team.setTrainer(trainer);
                return true;
            }
        }
        return false;
    }
    public List<Result> getBestTimeForSwimmer(int memberId, int choiceResultType) {
        CompetetiveSwimmer swimmer = null;
        for (CompetetiveSwimmer competetiveSwimmer : clubManagement.getCompetetiveSwimmers()) {
            if (competetiveSwimmer.getMemberId() == memberId) {
                swimmer = competetiveSwimmer;
            }
        }
        assert swimmer != null;
        List<Result> newResults = new ArrayList<>();
        switch (choiceResultType){
            case 1 -> {
                for (Result result : swimmer.getResults()){
                    if (result instanceof TrainingResult){
                        newResults.add(result);
                    }
                }
            }
            case 2 -> {
                for (Result result : swimmer.getResults()){
                    if (result instanceof CompetitionResult){
                        newResults.add(result);
                    }
                }
            }
            case 3 -> newResults.addAll(swimmer.getResults());
            default -> IO.println("Ugyldigt valg. Prøv igen");
        }
        newResults.sort(new ResultComparator());
        return newResults;
    }

    public int getNewTrainerId(){
        int highestTrainerId = 0;

        for (Trainer trainer : trainers) {
            if (trainer.getTrainerId() > highestTrainerId) {
                highestTrainerId = trainer.getTrainerId();
            }
        }
        return highestTrainerId + 1;
    }
}

