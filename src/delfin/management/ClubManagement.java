package delfin.management;

import delfin.comparators.*;
import delfin.domain.*;
import delfin.fees.*;

import java.time.LocalDate;
import java.util.*;

public class ClubManagement {
    private List<Member> members = new ArrayList<>();
    private List<MemberFee> fees = new ArrayList<>();
    private List<Trainer> trainers = new ArrayList<>();
    private Team juniorTeam = new Team("JuniorTeam", SwimmerAgeType.JUNIOR, null);
    private Team seniorTeam = new Team("SeniorTeam", SwimmerAgeType.SENIOR, null);

    public ClubManagement() {
    }

    public void addFee(MemberFee memberFee) {
        fees.add(memberFee);
    }

    public void addMember(Member member) {
        members.add(member);
    }

    public void removeMember(Member member) {
        members.remove(member);
    }

    public List<Member> getMembers() {
        return members;
    }

    public List<Trainer> getTrainers() {
        return trainers;
    }

    public void addTrainer(Trainer trainer) {
        trainers.add(trainer);
    }

    public List<CompetetiveSwimmer> getCompetetiveSwimmers() {
        ArrayList<CompetetiveSwimmer> competetiveSwimmers = new ArrayList<>();
        for (Member member : members) {
            if (member instanceof CompetetiveSwimmer) {
                CompetetiveSwimmer competetiveSwimmer = (CompetetiveSwimmer) member;
                competetiveSwimmers.add(competetiveSwimmer);
            }
        }
        return competetiveSwimmers;
    }

    public List<FitnessSwimmer> getFitnessSwimmers() {
        ArrayList<FitnessSwimmer> fitnessSwimmers = new ArrayList<>();
        for (Member member : members) {
            if (member instanceof FitnessSwimmer) {
                FitnessSwimmer fitnessSwimmer = (FitnessSwimmer) member;
                fitnessSwimmers.add(fitnessSwimmer);
            }
        }
        return fitnessSwimmers;
    }

    public Member findMemberByMemberId(int memberId) {
        for (Member member : members) {
            if (member.getMemberId() == memberId) {
                return member;
            }
        }
        return null;
    }

    public CompetetiveSwimmer findCompetetiveSwimmerByMemberId(int memberId) {
        for (Member member : members) {
            if (member instanceof CompetetiveSwimmer) {
                CompetetiveSwimmer competetiveSwimmer = (CompetetiveSwimmer) member;
                if (competetiveSwimmer.getMemberId() == memberId) {
                    return competetiveSwimmer;
                }
            }
        }
        return null;
    }

    public List<MemberFee> getFees() {
        return fees;
    }

    public List<MemberFee> getUnpaidFees(int memberId) {
        List<MemberFee> undpaidFees = new ArrayList<>();
        for (MemberFee memberFee : fees) {
            if (memberFee.getMember().getMemberId() == memberId && !memberFee.isPaid()) {
                undpaidFees.add(memberFee);
            }
        }
        return undpaidFees;
    }

    public boolean registerPayment(MemberFee memberFee) {
        if (memberFee.isPaid()) {
            return false;
        }
        memberFee.setPaid(true); //Ændrer værdien af paid fra false til true og regningen er derfor betalt.
        return true;
    }

    public PaymentResult createFee(Member member) {
        int memberAge = member.calculateAge(member.getDateOfBirth());
        MembershipType membershipType = member.getMembershipType();
        PassiveFeeCalculator passiveFee = new PassiveFeeCalculator();
        YouthFeeCalculator youthFee = new YouthFeeCalculator();
        SeniorFeeCalculator seniorFee = new SeniorFeeCalculator(memberAge);
        if (membershipType.equals(MembershipType.ACTIVE) && (memberAge < 18)) {
            addFee(new MemberFee(member, youthFee.calculateFee(), youthFee.calculateDueDate(LocalDate.now()), false));
            return PaymentResult.YOUTH_ACTIVE;
        }
        if (membershipType.equals(MembershipType.ACTIVE) && (memberAge <= 60)) {
            addFee(new MemberFee(member, seniorFee.calculateFee(), seniorFee.calculateDueDate(LocalDate.now()), false));
            return PaymentResult.SENIOR_ACTIVE;
        }
        if (membershipType.equals(MembershipType.ACTIVE) && (memberAge > 60)) {
            addFee(new MemberFee(member, seniorFee.calculateFee(), seniorFee.calculateDueDate(LocalDate.now()), false));
            return PaymentResult.SENIOR_ACTIVE_DISCOUNT;
        } else {
            addFee(new MemberFee(member, passiveFee.calculateFee(), passiveFee.calculateDueDate(LocalDate.now()), false));
            return PaymentResult.PASSIVE;
        }
    }

    public MemberFee getMemberFee(int memberId) {
        Member memberFound = null;
        for (Member member : members) {
            if (member.getMemberId() == memberId) {
                memberFound = member;
            }
        }
        if (memberFound != null) {
            for (MemberFee memberFee : fees) {
                if (memberFee.getMember().equals(memberFound)) {
                    return memberFee;
                }
            }
        }
        return null;
    }

    public int getNewMemberId() { //Finder højeste memberId i listen og ligger +1 oveni det nye der
        //bliver tildelt
        int highestMemberId = 0;

        for (Member member : members) {
            if (member.getMemberId() > highestMemberId) {
                highestMemberId = member.getMemberId();
            }
        }
        return highestMemberId + 1;
    }

    public List<MemberFee> getOverdueFees(LocalDate date) {
        List<MemberFee> overdueFees = new ArrayList<>();

        for (MemberFee memberFee : fees) {
            if (!memberFee.isPaid() && memberFee.getDueDate().isBefore(date)) {
                overdueFees.add(memberFee);
            }
        }
        return overdueFees;
    }

    public CompetetiveSwimmer fitnessSwimmerToCompetetiveSwimmer(int memberId) {
        Member member = findMemberByMemberId(memberId);

        if (member == null) {
            return null;
        }

        if (member instanceof CompetetiveSwimmer) {
            return (CompetetiveSwimmer) member;
        }
        CompetetiveSwimmer competetiveSwimmer = new CompetetiveSwimmer(member.getName(),
                member.getMemberId(),
                member.getDateOfBirth(),
                member.getMembershipType(),
                member.getSwimmerAgeType());

        for (MemberFee memberFee : fees) {
            if (memberFee.getMember().getMemberId() == memberId) {
                memberFee.setMember(competetiveSwimmer);
            }
        }
        members.remove(member);
        members.add(competetiveSwimmer);
        return competetiveSwimmer;
    }

    public List<MemberFee> getMemberFeesPayment(LocalDate date) {
        List<MemberFee> feesPayment = new ArrayList<>();

        for (MemberFee memberFee : fees) {
            if (memberFee.isPaid()) {
                feesPayment.add(memberFee);
            }
        }
        return feesPayment;
    }

    public int expectedIncome() {
        int expectedIncome = 0;

        for (MemberFee memberFee : fees) {
            expectedIncome = expectedIncome + memberFee.getFee();
        }
        return expectedIncome;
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

        for (CompetetiveSwimmer competetiveSwimmer : getCompetetiveSwimmers()) {
            competetiveSwimmer.setSwimmerAgeType();

            if (competetiveSwimmer.getSwimmerAgeType() == SwimmerAgeType.JUNIOR) {
                juniorTeam.addSwimmerToTeam(competetiveSwimmer);
            } else seniorTeam.addSwimmerToTeam(competetiveSwimmer);
        }

        juniorTeam.sortSwimmers();
        seniorTeam.sortSwimmers();
    }

    public Team getJuniorTeam() {
        makeTeam();
        return juniorTeam;
    }

    public Team getSeniorTeam() {
        makeTeam();
        return seniorTeam;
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
            competetiveSwimmers.sort(new SwimmerCompetitionTimeComparator(disciplin));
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
        for (CompetetiveSwimmer competetiveSwimmer : getCompetetiveSwimmers()) {
            if (competetiveSwimmer.getMemberId() == memberId) {
                swimmer = competetiveSwimmer;
            }
        }
        assert swimmer != null;
        List<Result> newResults = new ArrayList<>();
        if (choiceResultType == 1){
            for (Result result : swimmer.getResults()){
                if (result instanceof TrainingResult){
                    newResults.add(result);
                }
            }
        }
        if (choiceResultType == 2){
            for (Result result : swimmer.getResults()){
                if (result instanceof CompetitionResult){
                    newResults.add(result);
                }
            }
        } else if (choiceResultType == 3) {
            newResults.addAll(swimmer.getResults());
        }
        newResults.sort(new ResultComparator());
        return newResults;
    }
}
