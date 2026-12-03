package delfin.management;

import delfin.domain.Member;
import delfin.domain.MembershipType;
import delfin.fees.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class FeeManagement {
    private List<MemberFee> fees = new ArrayList<>();

    public void addFee(MemberFee memberFee) {
        fees.add(memberFee);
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
        for (MemberFee memberFee : fees) {
            if (memberFee.getMember().getMemberId() == memberId) {
                return memberFee;
            }
        }
        return null;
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
}
