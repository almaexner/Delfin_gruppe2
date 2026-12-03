package delfin;

import delfin.management.ClubManagement;
import delfin.filehandler.DatabaseLoader;
import delfin.management.FeeManagement;
import delfin.ui.UserInterface;

import java.io.IOException;

public class Main {
    static void main() throws IOException {
        FeeManagement feeManagement = new FeeManagement();
        ClubManagement clubManagement = new ClubManagement(feeManagement);
        DatabaseLoader databaseLoader = new DatabaseLoader();

        databaseLoader.createFiles();
        databaseLoader.loadData(clubManagement, feeManagement);

        UserInterface ui = new UserInterface(clubManagement, feeManagement);
        ui.run();
        IO.println("hej");

        databaseLoader.saveData(clubManagement, feeManagement);
    }
}