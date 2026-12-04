package delfin.ui;

import delfin.domain.*;
import delfin.management.ClubManagement;
import delfin.management.TeamManagement;

import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SwimmerUI {

    TeamManagement teamManagement;
    ClubManagement clubManagement;
    Print print;

    public SwimmerUI(ClubManagement clubManagement, TeamManagement teamManagement, Print print){
        this.teamManagement = teamManagement;
        this.clubManagement = clubManagement;
        this.print = print;
    }

    public void addDisciplin() {
        CompetetiveSwimmer competetiveSwimmer;

        while (true) {
            try {
                int memberId = Integer.parseInt(IO.readln("Indtast medlems id: "));
                clubManagement.fitnessSwimmerToCompetetiveSwimmer(memberId);
                competetiveSwimmer = clubManagement.findCompetetiveSwimmerByMemberId(memberId);
                if (competetiveSwimmer == null) {
                    IO.println("Der findes intet medlem med dette medlems id.");
                    return;
                }
                break;
            } catch (NumberFormatException e) {
                IO.println("Ugyldigt input. Indtast et tal.");
            }
        }

        Disciplin disciplin = chooseDisciplin();

        boolean added = competetiveSwimmer.addDisciplin(disciplin);
        if (added) {
            IO.println("Disciplinen er tilføjet.");
        } else {
            IO.println("Svømmeren har allerede denne disciplin.");
        }
    }
    public Disciplin chooseDisciplin() {
        while (true) {
            int userInput;
            print.showChooseDisciplinMenu();
            try {
                userInput = Integer.parseInt(IO.readln("Vælg disciplin: "));
            } catch (NumberFormatException e) {
                IO.println("Ugyldigt input. Indtast et tal.");
                continue;
            }

            switch (userInput) {
                case 1 -> {
                    return Disciplin.BUTTERFLY;
                }
                case 2 -> {
                    return Disciplin.CRAWL;
                }
                case 3 -> {
                    return Disciplin.BACK_CRAWL;
                }
                case 4 -> {
                    return Disciplin.BREASTSTROKE;
                }
                default -> IO.println("Ugyldigt valg. Prøv igen.");
            }
        }
    }

    public void createResultTime() {
        int memberId;
        while (true) {
            try {
                memberId = Integer.parseInt(IO.readln("Angiv medlemsnummer: "));
                break;
            } catch (NumberFormatException e) {
                IO.println("Medlemsnummer skal være et tal. prøv igen");
            }
        }
        CompetetiveSwimmer swimmer = clubManagement.findCompetetiveSwimmerByMemberId(memberId);
        if (swimmer == null) {
            IO.println("Medlem ikke fundet.");
            return;
        }

        Disciplin disciplin = chooseDisciplin();
        print.showResultTypeMenu();
        int choiceTrainingOrCompetition;

        while (true) {
            try {
                choiceTrainingOrCompetition = Integer.parseInt(IO.readln("Tryk 1 for træningsresultat eller 2 for stævneresultat"));
                if (choiceTrainingOrCompetition == 1 || choiceTrainingOrCompetition == 2) {
                    break;
                }
                IO.println("Du skal vælge 1 eller 2.");
            } catch (NumberFormatException e) {
                IO.println("Ugyldigt valg. Prøv igen.");
            }
        }
        if (choiceTrainingOrCompetition == 1) {
            if (swimmer.getDisciplins().contains(disciplin)) {
                String resultTime = IO.readln("Angiv tid for trnæningsresultatet i formatet: xx:xx:xx: ");
                LocalDate dateOfResult;
                while(true) {
                    try {
                        dateOfResult = LocalDate.parse(IO.readln("Angiv dato for træningsresultatet i formatet: yyyy-mm-dd:  "));
                        break;
                    } catch (DateTimeParseException e) {
                        IO.println("Ugyldig dato. Husk at brug formatet YYYY-MM-DD");
                    }
                }

                ResultTime resultTimeConverted = teamManagement.convertTime(resultTime);
                TrainingResult trainingResult = new TrainingResult(disciplin, resultTimeConverted, dateOfResult, ResultType.TRAINING);
                teamManagement.assignResult(swimmer, trainingResult);
                IO.println("Træningsresultat tilføjet!");
            } else {
                IO.println("Svømmeren er ikke registreret i denne disciplin. Tilføj discplininen i hovedmenuen, for at registrere træningsresultater");
            }

        } else if (choiceTrainingOrCompetition == 2) {
            if (swimmer.getDisciplins().contains(disciplin)) {
                String resultTime = IO.readln("Angiv tid for stævneresultatet i formatet: xx:xx:xx: ");
                LocalDate dateOfResult;
                while(true) {
                    try {
                        dateOfResult = LocalDate.parse(IO.readln("Angiv dato for stævneresultatet i formatet: yyyy-mm-dd:  "));
                        break;
                    } catch (DateTimeParseException e) {
                        IO.println("Ugyldig dato. Husk at brug formatet YYYY-MM-DD");
                    }
                }
                int placement;

                while (true) {
                    try {
                        placement = Integer.parseInt(IO.readln("Angiv placering."));

                        if (placement > 0) {
                            break;
                        }
                        IO.println("Placering kan ikke være 0 eller et minus tal.");
                    } catch (NumberFormatException e) {
                        IO.println("Indtast et tal. Prøv igen.");
                    }
                }

                ResultTime resultTimeConverted = teamManagement.convertTime(resultTime);
                CompetitionResult competitionResult = new CompetitionResult(disciplin, resultTimeConverted, dateOfResult, ResultType.COMPETETIVE, placement);
                teamManagement.assignResult(swimmer, competitionResult);
                IO.println("Stævnesresultat tilføjet!");
            } else {
                IO.println("Svømmeren er ikke registreret i denne disciplin. Tilføj discplininen i hovedmenuen, for at registrere stævnesresultater");
            }
        } else {
            IO.println("Ugyldigt input");
        }
    }

    public Team chooseTeam() {
        while (true) {
            int userInput;
            print.showTeamsMenu();
            try {
                userInput = Integer.parseInt(IO.readln("Vælg hold: "));
            } catch (NumberFormatException e) {
                IO.println("Ugyldigt input. Indtast et tal.");
                continue;
            }
            switch (userInput) {
                case 1 -> {
                    return teamManagement.getJuniorTeam();
                }
                case 2 -> {
                    return teamManagement.getSeniorTeam();
                }
                default -> IO.println("Ugyldigt valg. Indtast 1 eller 2.");
            }
        }
    }

    public void showTeams() {
        print.showTeamsMenu();
        int userChoice;

        while (true) {
            try {
                userChoice = Integer.parseInt(IO.readln("Angiv hvilket hold, du vil se: "));
                break;
            } catch (NumberFormatException e) {
                IO.println("Ugyldigt valg. Prøv igen.");
            }
        }
        switch (userChoice) {
            case 1 -> {
                IO.println("Medlemmer på juniorholdet:");
                for (CompetetiveSwimmer competetiveSwimmer : teamManagement.getJuniorTeam().getCompetetiveSwimmers()) {
                    IO.println(competetiveSwimmer);
                }
            }
            case 2 -> {
                IO.println("Medlemmer på seniorholdet");
                for (CompetetiveSwimmer competetiveSwimmer : teamManagement.getSeniorTeam().getCompetetiveSwimmers()) {
                    IO.println(competetiveSwimmer);
                }
            }
            default -> IO.println("Ugyldigt valg");
        }
    }

    public int chooseNumberOfSwimmers() {
        while (true) {
            try {
                int numberOfSwimmers = Integer.parseInt(IO.readln("Hvor mange svømmere vil du se?"));

                if (numberOfSwimmers > 0) {
                    return numberOfSwimmers;
                }
                IO.println("Antallet skal være større end 0.");
            } catch (NumberFormatException e) {
                IO.println("Ugyldigt input. Indtast et tal.");
            }
        }
    }

    public void showTopSwimmers() {
        print.showTopSwimmersMenu();
        int choiceMemberOrTeam = Integer.parseInt(IO.readln("Angiv dit valg: "));

        switch (choiceMemberOrTeam) {
            case 1 -> showBestTimeForTraining();
            case 2 -> showBestSwimmers();
            default -> IO.println("Ugyldigt valg. Prøv igen");
        }
    }

    public void createTrainer() {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8);
        IO.println("Angiv trænerens navn: ");
        String name = scanner.nextLine();
        int trainerId = teamManagement.getNewTrainerId();
        teamManagement.addTrainer(new Trainer(name, trainerId));
        IO.println("Træner oprettet med følgende ID: " + trainerId);
    }

    public void assignTrainer() {
        int trainerId;

        while (true) {
            try {
                trainerId = Integer.parseInt(IO.readln("Angiv trainerID: "));
                break;
            } catch (NumberFormatException e) {
                IO.println("Ugyldigt input. Indtast et tal.");
            }
        }
        Team team;
        print.showTeamsMenu();
        int choice;

        while (true) {
            try {
                choice = Integer.parseInt(IO.readln("Angiv valg af hold: "));
                break;
            } catch (NumberFormatException e) {
                IO.println("Ugyldigt valg.");
            }
        }
        switch (choice) {
            case 1 -> {
                team = teamManagement.getJuniorTeam();
                if (teamManagement.assignTrainerToTeam(trainerId, team)) {
                    IO.println("Træner tilføjet til juniorholdet");
                } else {
                    IO.println("Noget gik galt. Prøv igen");
                }
            }
            case 2 -> {
                team = teamManagement.getSeniorTeam();
                if (teamManagement.assignTrainerToTeam(trainerId, team)) {
                    IO.println("Træner tilføjet til seniorholdet");
                } else {
                    IO.println("Noget gik galt. Prøv igen");
                }
            }
            default -> IO.println("Ugyldigt valg. Prøv igen.");
        }
    }

    public void showBestTimeForTraining(){
        int memberId;
        int choiceResultType;
        while (true){
            try {
                memberId = Integer.parseInt(IO.readln("Angiv medlemsID: "));
                break;
            } catch (NumberFormatException e) {
                IO.println("Ugyldigt valg. Indtast et tal");
            }
        }
        print.showResultTypeMenu();
        choiceResultType = Integer.parseInt(IO.readln("Angiv valg:"));

        List<Result> results = new ArrayList<>(teamManagement.getBestTimeForSwimmer(memberId, choiceResultType));
        int rank = 1;
        for (Result result : results){
            IO.println(rank + ". " + result);
            rank++;
        }
    }

    public void showBestSwimmers(){
        Team team = chooseTeam();
        Disciplin disciplin = chooseDisciplin();
        int numberOfSwimmers = chooseNumberOfSwimmers();
        ResultType resultType;
        int resultTypeChoice;

        print.showResultTypeMenu();
        try {
            resultTypeChoice = Integer.parseInt(IO.readln("Angiv dit valg: "));
        } catch (NumberFormatException e) {
            IO.println("Indtast et tal");
            return;
        }
        switch (resultTypeChoice) {
            case 1 -> resultType = ResultType.TRAINING;
            case 2 -> resultType = ResultType.COMPETETIVE;
            default -> {
                IO.println("Ugyldigt valg. Tast 1 eller 2.");
                return;
            }
        }

        List<CompetetiveSwimmer> competetiveSwimmers = teamManagement.getTopSwimmers(team, disciplin, numberOfSwimmers, resultType);

        if (competetiveSwimmers.isEmpty()) {
            IO.println("Der er ingen konkurrencetider for denne disciplin på holdet.");
            return;
        }
        IO.println(team.getTeamName() + " - " + disciplin);

        int rank = 1;
        for (CompetetiveSwimmer competetiveSwimmer : competetiveSwimmers) {
            IO.println(rank + ". " + competetiveSwimmer.getName() + " (ID " + competetiveSwimmer.getMemberId() + ")");
            if (resultType == ResultType.COMPETETIVE) {
                IO.println("Bedste stævnetid: " + competetiveSwimmer.getBestCompetitionTime(disciplin));
            } else {
                IO.println("Bedste træningstid: " + competetiveSwimmer.getBestTrainingTime(disciplin));
            }
            rank++;
        }
    }
}
