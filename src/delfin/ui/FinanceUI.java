package delfin.ui;

import delfin.domain.Member;
import delfin.fees.MemberFee;
import delfin.management.ClubManagement;
import delfin.management.FeeManagement;

import java.time.LocalDate;
import java.util.List;

public class FinanceUI {
    ClubManagement clubManagement;
    FeeManagement feeManagement;

    public FinanceUI(ClubManagement clubManagement, FeeManagement feeManagement){
        this.clubManagement = clubManagement;
        this.feeManagement = feeManagement;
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
            IO.println("MedlemsID skal være et tal");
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
        IO.println("Forventet indkomst:");
        IO.println("------------------");
        IO.println("Beløb " + expectedIncome + " kr.");
    }
}
