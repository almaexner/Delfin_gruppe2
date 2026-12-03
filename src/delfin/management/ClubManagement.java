package delfin.management;

import delfin.comparators.*;
import delfin.domain.*;
import delfin.fees.*;

import java.time.LocalDate;
import java.util.*;

public class ClubManagement {
    private FeeManagement feeManagement;
    private List<Member> members = new ArrayList<>();
    private List<Trainer> trainers = new ArrayList<>();
    private Team juniorTeam = new Team("JuniorTeam", SwimmerAgeType.JUNIOR, null);
    private Team seniorTeam = new Team("SeniorTeam", SwimmerAgeType.SENIOR, null);

    public ClubManagement(FeeManagement feeManagement) {
        this.feeManagement = feeManagement;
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

        for (MemberFee memberFee : feeManagement.getFees()) {
            if (memberFee.getMember().getMemberId() == memberId) {
                memberFee.setMember(competetiveSwimmer);
            }
        }
        members.remove(member);
        members.add(competetiveSwimmer);
        return competetiveSwimmer;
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
}
