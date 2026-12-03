package delfin.ui;

public class Print {

    public void showStartMenu(){
        IO.println("===========");
        IO.println("1. Ledelse");
        IO.println("2. Kasserer");
        IO.println("3. Træner");
        IO.println("4. Medlem");
        IO.println("0. Afslut");
        IO.println("===========");
    }
    public void showManagementMenu(){
        IO.println("=====================");
        IO.println("1. Se alle medlemmer");
        IO.println("2. Opret ny træner");
        IO.println("0. Tilbage til hovedmenu");
        IO.println("=====================");
    }
    public void showFinanceMenu(){
        IO.println("============================");
        IO.println("1. Se regninger");
        IO.println("2. Medlemmer i restance");
        IO.println("3. Se betalte regninger");
        IO.println("4. Se forventet indkomst");
        IO.println("0. Tilbage til hovedmenu");
        IO.println("============================");
    }
    public void showTrainerMenu(){
        IO.println("===============================");
        IO.println("1. Tilføj disciplin til svømmer");
        IO.println("2. Se hold");
        IO.println("3. Registrer ny svømmetid");
        IO.println("4. Se bedste svømmetider");
        IO.println("5. Sæt ny træner på hold");
        IO.println("0. Tilbage til hovedmenu");
        IO.println("===============================");
    }
    public void showMemberMenu(){
        IO.println("=================");
        IO.println("1. Opret ny svømmer");
        IO.println("2. Ændrer medlemsstatus (aktiv/passiv)");
        IO.println("3. Betal kontingent");
        IO.println("0. Tilbage til brugermenu");
        IO.println("=================");
    }
    public void showChooseDisciplinMenu(){
        IO.println("==============");
        IO.println("1. Butterfly");
        IO.println("2. Crawl");
        IO.println("3. Rygcrawl");
        IO.println("4 Brystsvømning");
        IO.println("==============");
    }
    public void showTeamsMenu(){
        IO.println("---------------");
        IO.println("1. Juniorhold");
        IO.println("2. Seniorhold");
        IO.println("---------------");
    }
    public void showTopSwimmersMenu(){
        IO.println("---------------");
        IO.println("1. Medlem");
        IO.println("2. Hold");
        IO.println("---------------");
    }
    public void showResultTypeMenu(){
        IO.println("---------------");
        IO.println("1. Træningstider");
        IO.println("2. Stævnetider");
        IO.println("3. Begge");
        IO.println("---------------");
    }
    public void showChooseMembershipTypeMenu(){
        IO.println("---------------");
        IO.println("1. Aktiv");
        IO.println("2. Passiv");
        IO.println("---------------");
    }

}
