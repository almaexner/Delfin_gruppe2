package delfin.filehandler;

import delfin.domain.*;
import delfin.fees.MemberFee;
import delfin.management.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class DatabaseLoader {
    private FileHandler fitnessSwimmerFile;
    private FileHandler competetiveSwimmerFile;
    private FileHandler memberFeeFile;
    private FileHandler trainingResultFile;
    private FileHandler competitionResultFile;
    private FileHandler trainerFile;

    public DatabaseLoader() {
        CsvMapper mapper = new CsvMapper();

        fitnessSwimmerFile = new FileHandler(Path.of("fitnessSwimmers.csv"), mapper);
        competetiveSwimmerFile = new FileHandler(Path.of("competetiveSwimmers.csv"), mapper);
        memberFeeFile = new FileHandler(Path.of("memberFees.csv"), mapper);
        trainingResultFile = new FileHandler(Path.of("trainingResults.csv"), mapper);
        competitionResultFile = new FileHandler(Path.of("competitionResults.csv"), mapper);
        trainerFile = new FileHandler(Path.of("trainers.csv"), mapper);
    }

    public void createFiles() throws IOException {
        createFileIfNotExists(Path.of("fitnessSwimmers.csv"));
        createFileIfNotExists(Path.of("competetiveSwimmers.csv"));
        createFileIfNotExists(Path.of("memberFees.csv"));
        createFileIfNotExists(Path.of("trainingResults.csv"));
        createFileIfNotExists(Path.of("competitionResults.csv"));
        createFileIfNotExists(Path.of("trainers.csv"));
    }

    public void createFileIfNotExists(Path path) throws IOException {
        if (!Files.exists(path)) {
            Files.createFile(path);
        }
    }

    public void loadData(ClubManagement clubManagement, FeeManagement feeManagement, TeamManagement teamManagement) throws IOException {

        for (FitnessSwimmer fitnessSwimmer : fitnessSwimmerFile.loadFitnessSwimmer()) {
            fitnessSwimmer.setSwimmerAgeType();
            clubManagement.addMember(fitnessSwimmer);
        }

        for (CompetetiveSwimmer competetiveSwimmer : competetiveSwimmerFile.loadCompetetiveSwimmers()) {
            competetiveSwimmer.setSwimmerAgeType();
            clubManagement.addMember(competetiveSwimmer);
        }

        for (MemberFee memberFee : memberFeeFile.loadMemberFees(clubManagement)) {
            feeManagement.addFee(memberFee);
        }

        for (Trainer trainer : trainerFile.loadTrainerFromCsv()){
            teamManagement.addTrainer(trainer);
        }
        trainingResultFile.loadTrainingResults(clubManagement, teamManagement);
        competitionResultFile.loadCompetitionResults(clubManagement, teamManagement);
    }

    public void saveData(ClubManagement clubManagement, FeeManagement feeManagement, TeamManagement teamManagement) throws IOException {
        fitnessSwimmerFile.saveFitnessSwimmer(clubManagement.getFitnessSwimmers());
        competetiveSwimmerFile.saveCompetetiveSwimmer(clubManagement.getCompetetiveSwimmers());
        memberFeeFile.saveMemberFee(feeManagement.getFees());
        trainingResultFile.saveTrainingResults(clubManagement.getCompetetiveSwimmers());
        competitionResultFile.saveCompetitionResults(clubManagement.getCompetetiveSwimmers());
        trainerFile.saveTrainerToCsv(teamManagement.getTrainers());
    }
}
