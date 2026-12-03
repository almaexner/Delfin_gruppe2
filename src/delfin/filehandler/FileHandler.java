package delfin.filehandler;

import delfin.domain.*;
import delfin.fees.MemberFee;
import delfin.management.*;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class FileHandler {
    private Path path;
    private CsvMapper mapper;

    public FileHandler(Path path, CsvMapper mapper) {
        this.path = path;
        this.mapper = mapper;
    }

    //Fitness swimmer
    public void saveFitnessSwimmer(List<FitnessSwimmer> fitnessSwimmers) throws IOException {
        try (BufferedWriter writer = Files.newBufferedWriter(path)) {
            for (FitnessSwimmer fitnessSwimmer : fitnessSwimmers) {
                writer.write(mapper.fitnessSwimmerToCsv(fitnessSwimmer));
                writer.newLine();
            }
        }
    }

    public List<FitnessSwimmer> loadFitnessSwimmer() throws IOException {
        try (BufferedReader reader = Files.newBufferedReader(path)) {
            List<FitnessSwimmer> fitnessSwimmers = new ArrayList<>();
            String line;
            while ((line = reader.readLine()) != null) {
                fitnessSwimmers.add(mapper.csvToFitnessSwimmer(line));

            }
            return fitnessSwimmers;
        }
    }

    //Competetive Swimmer
    public void saveCompetetiveSwimmer(List<CompetetiveSwimmer> competetiveSwimmers) throws IOException {
        try (BufferedWriter writer = Files.newBufferedWriter(path)) {
            for (CompetetiveSwimmer competetiveSwimmer : competetiveSwimmers) {
                writer.write(mapper.competetiveSwimmertToCsv(competetiveSwimmer));
                writer.newLine();
            }
        }
    }


    public List<CompetetiveSwimmer> loadCompetetiveSwimmers() throws IOException {
        try (BufferedReader reader = Files.newBufferedReader(path)) {
            List<CompetetiveSwimmer> competetiveSwimmers = new ArrayList<>();
            String line;
            while ((line = reader.readLine()) != null) {
                competetiveSwimmers.add(mapper.csvToCompeteiveSwimmer(line));
            }
            return competetiveSwimmers;
        }
    }

    //Member Fees
    public void saveMemberFee(List<MemberFee> fees) throws IOException {
        try (BufferedWriter writer = Files.newBufferedWriter(path)) {
            for (MemberFee memberFee : fees) {
                writer.write(mapper.memberFeeToCsv(memberFee));
                writer.newLine();
            }
        }
    }

    public List<MemberFee> loadMemberFees(ClubManagement clubManagement) throws IOException {
        try (BufferedReader reader = Files.newBufferedReader(path)) {
            List<MemberFee> fees = new ArrayList<>();
            String line;
            while ((line = reader.readLine()) != null) {
                MemberFee memberFee = mapper.csvToMemberFee(line, clubManagement);

                if (memberFee != null) {
                    fees.add(memberFee);
                }
            }
            return fees;
        }
    }
    // Training results
    public void saveTrainingResults(List<CompetetiveSwimmer> competetiveSwimmers) throws IOException {
        try(BufferedWriter writer = Files.newBufferedWriter(path)) {
            for (CompetetiveSwimmer competetiveSwimmer : competetiveSwimmers) {
                for (Result result : competetiveSwimmer.getResults()) {
                    if (result instanceof TrainingResult) {
                        writer.write(mapper.trainingResultToCsv(competetiveSwimmer, (TrainingResult) result));
                        writer.newLine();
                    }
                }
            }
        }
    }

    public void loadTrainingResults(ClubManagement clubManagement, TeamManagement teamManagement) throws IOException {
        try (BufferedReader reader = Files.newBufferedReader(path)) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] tokens = line.split(",", -1);
                int memberId = Integer.parseInt(tokens[0]);
                CompetetiveSwimmer competetiveSwimmer = clubManagement.findCompetetiveSwimmerByMemberId(memberId);

                if (competetiveSwimmer != null) {
                    Result result = mapper.csvToTrainingResult(line, teamManagement);
                    teamManagement.assignResult(competetiveSwimmer, result);
                }
            }
        }
    }

    //Competition results
    public void saveCompetitionResults(List<CompetetiveSwimmer> competetiveSwimmers) throws IOException {
        try(BufferedWriter writer = Files.newBufferedWriter(path)) {
            for (CompetetiveSwimmer competetiveSwimmer : competetiveSwimmers) {
                for (Result result : competetiveSwimmer.getResults()) {
                    if (result instanceof CompetitionResult) {
                        writer.write(mapper.competitionResultToCsv(competetiveSwimmer, (CompetitionResult) result));
                        writer.newLine();
                    }
                }
            }
        }
    }

    public void loadCompetitionResults(ClubManagement clubManagement, TeamManagement teamManagement) throws IOException {
        try (BufferedReader reader = Files.newBufferedReader(path)) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] tokens = line.split(",", -1);
                int memberId = Integer.parseInt(tokens[0]);
                CompetetiveSwimmer competetiveSwimmer = clubManagement.findCompetetiveSwimmerByMemberId(memberId);

                if(competetiveSwimmer != null) {
                    Result result = mapper.csvToCompetitionResult(line, teamManagement);
                    teamManagement.assignResult(competetiveSwimmer, result);
                }
            }
        }
    }
    // Trainer
    public List<Trainer> loadTrainerFromCsv() throws IOException{
        List<Trainer> trainers = new ArrayList<>();
        try(BufferedReader reader = Files.newBufferedReader(path)){
            String line;

            while ((line = reader.readLine()) != null){
                Trainer trainer = mapper.csvToTrainer(line);
                trainers.add(trainer);
            }
        }
        return trainers;
    }
    public void saveTrainerToCsv(List<Trainer> trainers) throws IOException{
        try(BufferedWriter writer = Files.newBufferedWriter(path)){
            for (Trainer trainer : trainers){
                writer.write(mapper.trainerToCsv(trainer));
                writer.newLine();
            }
        }
    }
}
