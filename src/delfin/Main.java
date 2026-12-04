package delfin;

import delfin.management.ClubManagement;
import delfin.filehandler.DatabaseLoader;
import delfin.management.*;
import delfin.ui.*;

import java.io.IOException;

public class Main {
    static void main() throws IOException {
        FeeManagement feeManagement = new FeeManagement();
        ClubManagement clubManagement = new ClubManagement(feeManagement);
        TeamManagement teamManagement = new TeamManagement(clubManagement);
        DatabaseLoader databaseLoader = new DatabaseLoader();
        Print print = new Print();
        MemberUI memberUI = new MemberUI(clubManagement, feeManagement, print);
        FinanceUI financeUI = new FinanceUI(clubManagement, feeManagement);
        SwimmerUI swimmerUI = new SwimmerUI(clubManagement, teamManagement, print);

        databaseLoader.createFiles();
        databaseLoader.loadData(clubManagement, feeManagement, teamManagement);

        UserInterface ui = new UserInterface(clubManagement, feeManagement, teamManagement, print, memberUI, financeUI, swimmerUI);
        ui.run();

        databaseLoader.saveData(clubManagement, feeManagement, teamManagement);
    }
}