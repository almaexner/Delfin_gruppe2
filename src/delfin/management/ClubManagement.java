package delfin.management;

import delfin.comparators.*;
import delfin.domain.*;
import delfin.fees.*;

import java.util.*;

public class ClubManagement {
    private FeeManagement feeManagement;
    private List<Member> members = new ArrayList<>();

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
}
