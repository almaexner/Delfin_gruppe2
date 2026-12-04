package delfin.ui;

import delfin.domain.FitnessSwimmer;
import delfin.domain.Member;
import delfin.domain.MembershipType;
import delfin.management.ClubManagement;
import delfin.management.FeeManagement;

import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class MemberUI {
    UserInterface userInterface;
    ClubManagement clubManagement;
    FeeManagement feeManagement;
    Print print;

    public MemberUI(ClubManagement clubManagement, FeeManagement feeManagement, Print print){
        this.clubManagement = clubManagement;
        this.feeManagement = feeManagement;
        this.print = print;
    }

    public void createMember() {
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
        IO.println("Medlemmet: " + member.getName() + " er oprettet og fået første regning.");

    }

    private MembershipType chooseMembershipStatus() {
        while (true) {
            print.showChooseMembershipTypeMenu();
            int userInput = Integer.parseInt(IO.readln("Vælg aktivitetsstatus: "));
            switch (userInput){
                case 1 -> {
                    return MembershipType.ACTIVE;
                }
                case 2 -> {
                    return MembershipType.PASSIVE;
                }
                default -> IO.println("Ugyldigt valg. Prøv igen");
            }
        }
    }

    public void changeMembershipStatus() {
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
}
