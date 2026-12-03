package delfin;

import delfin.management.ClubManagement;
import delfin.filehandler.DatabaseLoader;
import delfin.management.*;
import delfin.ui.Print;
import delfin.ui.UserInterface;

import java.io.IOException;

public class Main {
    static void main() throws IOException {
        FeeManagement feeManagement = new FeeManagement();
        ClubManagement clubManagement = new ClubManagement(feeManagement);
        TeamManagement teamManagement = new TeamManagement(clubManagement);
        DatabaseLoader databaseLoader = new DatabaseLoader();

        databaseLoader.createFiles();
        databaseLoader.loadData(clubManagement, feeManagement, teamManagement);

        UserInterface ui = new UserInterface(clubManagement, feeManagement, teamManagement, new Print());
        ui.run();

        databaseLoader.saveData(clubManagement, feeManagement, teamManagement);
    }
}