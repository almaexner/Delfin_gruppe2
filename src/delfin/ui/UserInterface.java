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
    private Print print;
    private MemberUI memberUI;
    private FinanceUI financeUI;
    private SwimmerUI swimmerUI;

    public UserInterface(Print print, MemberUI memberUI, FinanceUI financeUI, SwimmerUI swimmerUI) {
        this.print = print;
        this.memberUI = memberUI;
        this.financeUI = financeUI;
        this.swimmerUI = swimmerUI;
    }

    public void run() {
        while (isRunning) {
            int userInput;
            print.showStartMenu();
            try {
                userInput = Integer.parseInt(IO.readln("\nAngiv valg: "));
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
            print.showManagementMenu();
            try {
                userInput = Integer.parseInt(IO.readln("Indtast dit valg: "));
            } catch (NumberFormatException e) {
                IO.println("Ugyldigt input. Indtast et tal.");
                continue;
            }
            switch (userInput) {
                case 1 -> memberUI.showMembers();
                case 2 -> swimmerUI.createTrainer();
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
            print.showFinanceMenu();
            try {
                userInput = Integer.parseInt(IO.readln("\nIndtast dit valg: "));
            } catch (NumberFormatException e) {
                IO.println("Ugyldigt input. Indtast et tal.");
                continue;
            }
            switch (userInput) {
                case 1 -> financeUI.showFees();
                case 2 -> financeUI.showOverdueFees();
                case 3 -> financeUI.showMemberFeesPayment();
                case 4 -> financeUI.showExpectedIncome();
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
            print.showTrainerMenu();
            try {
                userInput = Integer.parseInt(IO.readln("\nIndtast dit valg: "));
            } catch (NumberFormatException e) {
                IO.println("Ugyldigt input. Indtast et tal.");
                continue;
            }
            switch (userInput) {
                case 1 -> swimmerUI.addDisciplin();
                case 2 -> swimmerUI.showTeams();
                case 3 -> swimmerUI.createResultTime();
                case 4 -> swimmerUI.showTopSwimmers();
                case 5 -> swimmerUI.assignTrainer();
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
            print.showMemberMenu();
            try {
                userInput = Integer.parseInt(IO.readln("\nIndtast dit valg: "));
            } catch (NumberFormatException e) {
                IO.println("Ugyldigt input. Indtast et tal.");
                continue;
            }
            switch (userInput) {
                case 1 -> memberUI.createMember();
                case 2 -> memberUI.changeMembershipStatus();
                case 3 -> financeUI.payFee();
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
}


