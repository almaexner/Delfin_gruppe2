package delfin.ui;

import delfin.fees.MemberFee;
import delfin.domain.*;
import delfin.management.*;

import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class UserInterface {
    private String managementPassword = "management";
    private String financePassword = "finance";
    private String trainerPassword = "trainer";
    private boolean isRunning = true;
    private ClubManagement clubManagement;
    private FeeManagement feeManagement;
    private TeamManagement teamManagement;

    public UserInterface(ClubManagement clubManagement, FeeManagement feeManagement, TeamManagement teamManagement) {
        this.clubManagement = clubManagement;
        this.feeManagement = feeManagement;
        this.teamManagement = teamManagement;
    }

    public void run() {
        while (isRunning) {
            int userInput;
            IO.println("===========");
            IO.println("1. Ledelse");
            IO.println("2. Kasserer");
            IO.println("3. Træner");
            IO.println("4. Medlem");
            IO.println("0. Afslut");
            IO.println("===========");

            try {
                userInput = Integer.parseInt(IO.readln("\nVælg bruger: "));
            } catch (NumberFormatException e) {
                IO.println("Ugyldigt input. Indtast et tal.");
                continue;
            }
            switch (userInput) {
                case 1 -> managementMenu();
                case 2 -> financeMenu();
                case 3 -> trainerMenu();
                case 4 -> memberMenu();
                case 0 -> isRunning = false;
                default -> IO.println("Ugyldigt valg. Prøv igen");
            }
        }
    }

    private void managementMenu() {
        String[] passwords = {managementPassword};
        password(passwords);

        while (isRunning) {
            int userInput;
            IO.println("===========");
            IO.println("1. Se alle medlemmer");
            IO.println("2. Opret ny træner");
            IO.println("0. Tilbage til brugermnu");
            IO.println("===========");

            try {
                userInput = Integer.parseInt(IO.readln("Indtast dit valg: "));
            } catch (NumberFormatException e) {
                IO.println("Ugyldigt input. Indtast et tal.");
                continue;
            }
            switch (userInput) {
                case 1 -> showMembers();
                case 2 -> createTrainer();
                case 0 -> {
                    return;
                }
                default -> IO.println("Ugyldigt valg. Prøv igen.");
            }
        }

    }

    private void financeMenu() {
        String[] passwords = {managementPassword, financePassword};
        password(passwords);

        while (isRunning) {
            int userInput;
            IO.println("============================");
            IO.println("1. Se regninger");
            IO.println("2. Medlemmer i restance");
            IO.println("3. Se betalte regninger");
            IO.println("4. Se forventet indkomst");
            IO.println("0. Tilbage til brugermenu");
            IO.println("============================");
            try {
                userInput = Integer.parseInt(IO.readln("\nIndtast dit valg: "));
            } catch (NumberFormatException e) {
                IO.println("Ugyldigt input. Indtast et tal.");
                continue;
            }
            switch (userInput) {
                case 1 -> showFees();
                case 2 -> showOverdueFees();
                case 3 -> showMemberFeesPayment();
                case 4 -> showExpectedIncome();
                case 0 -> {
                    return;
                }
                default -> IO.println("Ugyldigt valg. Prøv igen.");
            }
        }

    }

    private void trainerMenu() {
        String[] passwords = {managementPassword, trainerPassword};
        password(passwords);

        while (isRunning) {
            int userInput;
            IO.println("===============================");
            IO.println("1. Tilføj disciplin til svømmer");
            IO.println("2. Se hold");
            IO.println("3. Registrer ny svømmetid");
            IO.println("4. Se bedste svømmetider");
            IO.println("5. Sæt ny træner på hold");
            IO.println("0. Tilbage til brugermenu");
            IO.println("===============================");
            try {
                userInput = Integer.parseInt(IO.readln("\nIndtast dit valg: "));
            } catch (NumberFormatException e) {
                IO.println("Ugyldigt input. Indtast et tal.");
                continue;
            }
            switch (userInput) {
                case 1 -> addDisciplin();
                case 2 -> showTeams();
                case 3 -> createResultTime();
                case 4 -> showTopSwimmers();
                case 5 -> assignTrainer();
                case 0 -> {
                    return;
                }
                default -> IO.println("ugyldigt valg. Prøv igen.");
            }
        }

    }

    private void memberMenu() {
        while (isRunning) {
            int userInput;
            IO.println("=================");
            IO.println("1. Opret ny svømmer");
            IO.println("2. Ændrer medlemsstatus (aktiv/passiv)");
            IO.println("3. Betal kontingent");
            IO.println("0. Tilbage til brugermenu");
            IO.println("=================");
            try {
                userInput = Integer.parseInt(IO.readln("\nIndtast dit valg: "));
            } catch (NumberFormatException e) {
                IO.println("Ugyldigt input. Indtast et tal.");
                continue;
            }
            switch (userInput) {
                case 1 -> createMember();
                case 2 -> changeMembershipStatus();
                case 3 -> payFee();
                case 0 -> {
                    return;
                }
                default -> IO.println("Ugyldigt valg. Prøv igen.");
            }
        }
    }

    public void password(String[] passwords) {
        while (true) {
            String userTryPassword = IO.readln("Indtast adgangskode: ");
            boolean correctPassword = false;

            for (String password : passwords) {
                if (userTryPassword.equals(password)) {
                    correctPassword = true;
                    break;
                }
            }

            if (correctPassword) {
                break;
            }

            IO.println("Forkert adgangskode. Prøv igen.");
        }
    }

    public void payFee() {
        try {
            int memberId = Integer.parseInt(IO.readln("Angiv medlemsnummer: "));
            Member member = clubManagement.findMemberByMemberId(memberId);
            if (member == null) {
                IO.println("Der findes ikke et medlem med dette medlemsnummer.");
                return;
            }

            List<MemberFee> unpaidFees = feeManagement.getUnpaidFees(memberId);
            if (unpaidFees.isEmpty()) {
                IO.println("Du har ingen ubetalte regninger.");
                return;
            }

            for (MemberFee memberFee : unpaidFees) {
                IO.println(memberFee);
                String userAnswer = IO.readln("Vil du betale denne regning? (ja/nej): ");
                if (userAnswer.equalsIgnoreCase("ja")) {
                    feeManagement.registerPayment(memberFee);
                    IO.println("Regningen er betalt.");
                }
            }
        } catch (NumberFormatException e) {
            IO.println("Medlems Id skal være et tal");
        }
    }

    public void showFees() {
        if (feeManagement.getFees().isEmpty()) {
            IO.println("Der er ingen regninger.");
            return;
        }
        for (MemberFee memberFee : feeManagement.getFees()) {
            IO.println(memberFee);
        }
    }

    public void showOverdueFees() {
        List<MemberFee> overdueFees = feeManagement.getOverdueFees(LocalDate.now());

        if (overdueFees.isEmpty()) {
            IO.println("Der er ingen medlemmer i restance.");
            return;
        }
        for (MemberFee memberFee : overdueFees) {
            IO.println(memberFee);
        }
    }

    public void showMemberFeesPayment() {
        List<MemberFee> feesPayment = feeManagement.getMemberFeesPayment();

        if (feesPayment.isEmpty()) {
            IO.println("Ingen betalte regninger.");
            return;
        }
        for (MemberFee memberFee : feesPayment) {
            IO.println(memberFee);
        }
    }

    public void showExpectedIncome() {
        int expectedIncome = feeManagement.expectedIncome();

        IO.println(expectedIncome);
    }

    private void createMember() {
        IO.println("Angiv medlemmets navn: ");
        //Scanner bruges for at kunne bruge UTF-8. Dette tager højde for fremmede sprog eks. æ ø å.
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8);
        String name = scanner.nextLine();
        IO.println(name);
        int memberId = clubManagement.getNewMemberId();
        IO.println("Dit medlems ID er: " + memberId);
        LocalDate birthday;

        while (true) {
            try {
                birthday = LocalDate.parse(IO.readln("Indtast fødselsdato (YYYY-MM-DD): "));

                if (birthday.isAfter(LocalDate.now())) {
                    IO.println("Fødselsdatoen kan ikke være ude i fremtiden.");
                    continue;
                }
                break;
            } catch (DateTimeParseException e) {
                IO.println("Ugyldig dato. Husk at brug formatet YYYY-MM-DD");
            }
        }
        MembershipType membershipType = chooseMembershipStatus();
        FitnessSwimmer member = new FitnessSwimmer(name, memberId, birthday, membershipType, null);
        member.setSwimmerAgeType();

        clubManagement.addMember(member);
        feeManagement.createFee(member);
        IO.println("Medlemmet " + member.getName() + ": er oprettet og fået første regning.");

    }

    private MembershipType chooseMembershipStatus() {
        while (true) {
            String userInput = IO.readln("Vælg aktivitetsstatus: \n" +
                    "1. Aktiv\n" +
                    "2. Passiv\n");
            if (userInput.equals("1")) {
                return MembershipType.ACTIVE;
            } else if (userInput.equals("2")) {
                return MembershipType.PASSIVE;
            } else {
                IO.println("Ugyldigt valg");
            }
        }
    }

    private void changeMembershipStatus() {
        int memberId;

        while (true) {
            try {
                memberId = Integer.parseInt(IO.readln("Indtast medlems id: "));
                break;
            } catch (NumberFormatException e) {
                IO.println("Ugyldigt input. Indtast et tal.");
            }
        }
        Member member = clubManagement.findMemberByMemberId(memberId);

        if (member == null) {
            IO.println("Der findes intet medlem med dette medlems id.");
            return;
        }

        MembershipType membershipType = chooseMembershipStatus();
        member.setMembershipType(membershipType);
        IO.println("Medlemsstatus er ændret for: " + member.getName());
    }

    public void showMembers() {
        if (clubManagement.getMembers().isEmpty()) {
            IO.println("Der er ingen medlemmer.");
            return;
        }
        for (Member member : clubManagement.getMembers()) {
            IO.println(member);
        }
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
        IO.println("1. Træningsresultat");
        IO.println("2. Stævneresultat");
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

    public Disciplin chooseDisciplin() {
        while (true) {
            int userInput;
            IO.println("==============");
            IO.println("1. Butterfly");
            IO.println("2. Crawl");
            IO.println("3. Rygcrawl");
            IO.println("4 Brystsvømning");
            IO.println("==============");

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

    public Team chooseTeam() {
        while (true) {
            int userInput;
            IO.println("1. Juniorhold");
            IO.println("2. Seniorhold");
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
        IO.println("1. Juniorhold");
        IO.println("2. Seniorhold");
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
        IO.println("Hvilken menu vil du tilgå?");
        IO.println("1. Medlem");
        IO.println("2. Hold");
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
        int trainerId;
        while (true) {
            try {
                trainerId = Integer.parseInt(IO.readln("Angiv trainerID: "));
                break;
            } catch (NumberFormatException e) {
                IO.println("Ugyldigt input. Indtast et tal.");
            }
        }
        for (Trainer trainer : teamManagement.getTrainers()) {
            if (trainer.getTrainerId() == trainerId) {
                IO.println("Træner med det ID findes allerede. Prøv igen.");
                return;
            }
        }
        teamManagement.addTrainer(new Trainer(name, trainerId));
        IO.println("Træner oprettet");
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
        IO.println("1. Juniohold");
        IO.println("2. Seniorhold");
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
        IO.println("1. Træningstider");
        IO.println("2. Stævnetider");
        IO.println("3. Begge");
        choiceResultType = Integer.parseInt(IO.readln("Angiv valg:"));

        List<Result> results = new ArrayList<>(clubManagement.getBestTimeForSwimmer(memberId, choiceResultType));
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

        IO.println("1. Træningstider");
        IO.println("2. Stævnetider");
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

        List<CompetetiveSwimmer> competetiveSwimmers = clubManagement.getTopSwimmers(team, disciplin, numberOfSwimmers, resultType);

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


