package delfin;

import delfin.management.ClubManagement;
import delfin.filehandler.DatabaseLoader;
import delfin.ui.UserInterface;

import java.io.IOException;

public class Main {
    static void main() throws IOException {
        ClubManagement clubManagement = new ClubManagement();
        DatabaseLoader databaseLoader = new DatabaseLoader();

        databaseLoader.createFiles();
        databaseLoader.loadData(clubManagement);

        UserInterface ui = new UserInterface(clubManagement);
        ui.run();
        IO.println("hej");

        databaseLoader.saveData(clubManagement);
    }
}