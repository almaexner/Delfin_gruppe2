package delfin.fees;

import delfin.domain.Member;

import java.time.LocalDate;
import java.util.Objects;

public class MemberFee {
    private LocalDate dueDate;
    private Member member;
    private int fee;
    private boolean paid;

    public MemberFee(Member member, int fee, LocalDate dueDate, boolean paid) {
        this.member = member;
        this.fee = fee;
        this.dueDate = dueDate;
        this.paid = paid;
    }

    public Member getMember() {
        return member;
    }

    public int getFee() {
        return fee;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public boolean isPaid() {
        return paid;
    }

    public void setPaid(boolean paid) {
        this.paid = paid;
    }

    public void setMember(Member member) {
        this.member = member;
    }

    @Override
    public String toString() {
        String status = "Ubetalt";

        if (paid) {
            status = "Betalt";
        }
        return "Regning for " + member + "\n" +
                "Beløb: " + fee + "\n" +
                "Betalingsfrist: " + dueDate +
                "\n Status: " + status;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        MemberFee memberFee = (MemberFee) o;
        return fee == memberFee.fee && paid == memberFee.paid && Objects.equals(dueDate, memberFee.dueDate) && Objects.equals(member, memberFee.member);
    }

    @Override
    public int hashCode() {
        return Objects.hash(dueDate, member, fee, paid);
    }
}
