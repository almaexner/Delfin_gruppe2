import delfin.domain.*;
import delfin.fees.*;
import delfin.management.ClubManagement;
import delfin.management.FeeManagement;
import delfin.ui.UserInterface;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

public class ClubManagementTest {

        @Test
    void addFeeTest() {
        //Arrange
        FeeManagement feeManagement = new FeeManagement();
        FitnessSwimmer fitnessSwimmer = new FitnessSwimmer("Alma", 1, LocalDate.of(1999, 9, 18), MembershipType.ACTIVE, SwimmerAgeType.SENIOR);
        MemberFee memberFee = new MemberFee(fitnessSwimmer, 1600, LocalDate.of(2027, 1, 1), false);

        //Act
        feeManagement.addFee(memberFee);
        List<MemberFee> actual = List.of(memberFee);

        //Assert
        assertEquals(1, feeManagement.getFees().size()); //Sammenligner antal fee's i listen.
        assertEquals(feeManagement.getFees(), actual); //Sammenligner hvad der står i listen.
    }


    @Test
    void addMemberTest() {
        //Arrange
        FeeManagement feeManagement = new FeeManagement();
        ClubManagement cM = new ClubManagement(feeManagement);
        FitnessSwimmer fitnessSwimmer = new FitnessSwimmer("Alma", 1, LocalDate.of(1999, 9, 18), MembershipType.ACTIVE, SwimmerAgeType.SENIOR);

        //Act
        cM.addMember(fitnessSwimmer);
        List<Member> actual = List.of(fitnessSwimmer);

        //Assert
        assertEquals(1, cM.getMembers().size()); //Sammenligner antal medlemmer i listen.
        assertEquals(cM.getMembers(), actual); //Sammenligner hvad der står i listen.
    }

    @Test
    void removeMemberTest() {
        //Arrange
        FeeManagement feeManagement = new FeeManagement();
        ClubManagement cM = new ClubManagement(feeManagement);
        FitnessSwimmer member1 = new FitnessSwimmer("Alma", 1, LocalDate.of(1999, 9, 18), MembershipType.ACTIVE, SwimmerAgeType.SENIOR);
        FitnessSwimmer member2 = new FitnessSwimmer("Harry", 2, LocalDate.of(2003, 10, 8), MembershipType.ACTIVE, SwimmerAgeType.SENIOR);
        FitnessSwimmer member3 = new FitnessSwimmer("Jacob", 3, LocalDate.of(1997, 7, 14), MembershipType.ACTIVE, SwimmerAgeType.SENIOR);

        cM.addMember(member1); //3 medlemmer er tilføjet
        cM.addMember(member2);
        cM.addMember(member3);

        //Act
        cM.removeMember(member1);
        // List<delfin.domain.Member> expected = List.of(member2, member3);

        //Assert
        assertEquals(2, cM.getMembers().size()); //Check at den har fjernet 1 medlem og nu har 2 i listen
    }

    @Test
    public void findMemberByMemberIdTest() {
        //Arrange
        FeeManagement feeManagement = new FeeManagement();
        ClubManagement cM = new ClubManagement(feeManagement);
        FitnessSwimmer member1 = new FitnessSwimmer("Alma", 1, LocalDate.of(1999, 9, 18), MembershipType.ACTIVE, SwimmerAgeType.SENIOR);
        FitnessSwimmer member2 = new FitnessSwimmer("Harry", 2, LocalDate.of(2003, 10, 8), MembershipType.ACTIVE, SwimmerAgeType.SENIOR);

        cM.addMember(member1);
        cM.addMember(member2);

        //Act
        Member actual = cM.findMemberByMemberId(2); //actual = 2

        //Assert
        assertEquals(member2, actual);

    }

    @Test
    void couldNotFindMemberByMemberIdTest() {
        //Arrange
        FeeManagement feeManagement = new FeeManagement();
        ClubManagement cM = new ClubManagement(feeManagement);
        FitnessSwimmer member1 = new FitnessSwimmer("Alma", 1, LocalDate.of(1999, 9, 18), MembershipType.ACTIVE, SwimmerAgeType.SENIOR);
        FitnessSwimmer member2 = new FitnessSwimmer("Harry", 2, LocalDate.of(2003, 10, 8), MembershipType.ACTIVE, SwimmerAgeType.SENIOR);

        cM.addMember(member1);
        cM.addMember(member2);

        //Act
        Member actual = cM.findMemberByMemberId(10); //actual = 10

        //Assert
        assertNotEquals(member1, actual);
    }

    @Test
    void createFeeSeniorActiveFeeTest() {
        //Arrange
        FeeManagement feeManagement = new FeeManagement();
        ClubManagement cM = new ClubManagement(feeManagement);
        FitnessSwimmer member1 = new FitnessSwimmer("Alma", 1, LocalDate.of(1999, 9, 18), MembershipType.ACTIVE, SwimmerAgeType.SENIOR);
        FitnessSwimmer member2 = new FitnessSwimmer("Harry", 2, LocalDate.now().minusYears(18), MembershipType.ACTIVE, SwimmerAgeType.SENIOR);
        FitnessSwimmer member3 = new FitnessSwimmer("Jacob", 3, LocalDate.now().minusYears(60), MembershipType.ACTIVE, SwimmerAgeType.SENIOR);

        cM.addMember(member1);
        cM.addMember(member2);
        cM.addMember(member3);

        LocalDate duedate = LocalDate.of(LocalDate.now().getYear()+1,1,1);

        MemberFee memberFee1 = new MemberFee(member1, 1600, duedate, false);
        MemberFee memberFee2 = new MemberFee(member2, 1600, duedate, false);
        MemberFee memberFee3 = new MemberFee(member3, 1600, duedate, false);

        List<MemberFee> expectedFees = new ArrayList<>();
        expectedFees.add(memberFee1);
        expectedFees.add(memberFee2);
        expectedFees.add(memberFee3);

        //Act
        feeManagement.createFee(member1);
        feeManagement.createFee(member2);
        feeManagement.createFee(member3);
        List<MemberFee> actualFees = feeManagement.getFees();


        //Assert
        assertEquals(expectedFees, actualFees);
    }

   @Test
    void createFeeSeniorPassiveFeeTest() {
        //Arrange
       FeeManagement fM = new FeeManagement();
        ClubManagement cM = new ClubManagement(fM);
        FitnessSwimmer member1 = new FitnessSwimmer("Alma", 1, LocalDate.now().minusYears(18), MembershipType.PASSIVE, SwimmerAgeType.SENIOR);
        FitnessSwimmer member2 = new FitnessSwimmer("Harry", 2, LocalDate.now().minusYears(61), MembershipType.PASSIVE, SwimmerAgeType.SENIOR);

        cM.addMember(member1);
        cM.addMember(member2);

        LocalDate dueDate = LocalDate.of(LocalDate.now().getYear() +1, 1, 1);

        MemberFee memberFee1 = new MemberFee(member1, 500, dueDate, false);
        MemberFee memberFee2 = new MemberFee(member2, 500, dueDate, false);

        List<MemberFee> expectedFees = new ArrayList<>();
        expectedFees.add(memberFee1);
        expectedFees.add(memberFee2);

        //Act
        fM.createFee(member1);
        fM.createFee(member2);
        List<MemberFee> actualFees = fM.getFees();


        //Assert
        assertEquals(expectedFees, actualFees);
    }

    @Test
    void createFeeSeniorActiveDiscountFeeTest() {
        //Arrange
        FeeManagement fM = new FeeManagement();
        ClubManagement cM = new ClubManagement(fM);
        FitnessSwimmer member1 = new FitnessSwimmer("Alma", 1, LocalDate.now().minusYears(61), MembershipType.ACTIVE, SwimmerAgeType.SENIOR);
        FitnessSwimmer member2 = new FitnessSwimmer("Harry", 2, LocalDate.now().minusYears(60), MembershipType.ACTIVE, SwimmerAgeType.SENIOR);

        cM.addMember(member1);
        cM.addMember(member2);

        LocalDate dueDate = LocalDate.of(LocalDate.now().getYear() +1, 1, 1);

        MemberFee memberFee1 = new MemberFee(member1, 1200, dueDate, false);
        MemberFee memberFee2 = new MemberFee(member2, 1600, dueDate, false);

        List<MemberFee> expectedFees = new ArrayList<>();
        expectedFees.add(memberFee1);
        expectedFees.add(memberFee2);


        //Act
        fM.createFee(member1);
        fM.createFee(member2);
        List<MemberFee> actualFees = fM.getFees();

        //Assert
        assertEquals(expectedFees, actualFees);
    }

    @Test
    void createFeeYouthActiveFeeTest() {
        //Arrange
        FeeManagement fM = new FeeManagement();
        ClubManagement cM = new ClubManagement(fM);
        FitnessSwimmer member1 = new FitnessSwimmer("Alma", 1, LocalDate.now().minusYears(17), MembershipType.ACTIVE, SwimmerAgeType.JUNIOR);

        cM.addMember(member1);

        LocalDate dueDate = LocalDate.of(LocalDate.now().getYear() +1, 1, 1 );

        MemberFee memberFee = new MemberFee(member1, 1000, dueDate, false);

        List<MemberFee> expectesFees = new ArrayList<>();
        expectesFees.add(memberFee);

        //Act
        fM.createFee(member1);
        List<MemberFee> actualFees = fM.getFees();

        //Assert
        assertEquals(expectesFees, actualFees);
    }

    //@Test
    void createFeeYouthPassiveFeeTest() {
        //Arrange
        FeeManagement fM = new FeeManagement();
        ClubManagement cM = new ClubManagement(fM);
        FitnessSwimmer member1 = new FitnessSwimmer("Alma", 1, LocalDate.now().minusYears(17), MembershipType.PASSIVE, SwimmerAgeType.JUNIOR);

        cM.addMember(member1);

        LocalDate dueDate = LocalDate.of(LocalDate.now().getYear() +1, 1, 1 );

        MemberFee memberFee = new MemberFee(member1, 1000, dueDate, false);

        List<MemberFee> expectesFees = new ArrayList<>();
        expectesFees.add(memberFee);

        //Act
        fM.createFee(member1);
        List<MemberFee> actualFees = fM.getFees();

        //Assert
        assertEquals(expectesFees, actualFees);
    }
    @Test
    void testCreatedMemberGetsAutomaticallyAssignedMemberId() {
        //Arrange
        FeeManagement fM = new FeeManagement();
        ClubManagement clubManagement = new ClubManagement(fM);

        //Act
        FitnessSwimmer member1 = new FitnessSwimmer("Jørgen Leth", clubManagement.getNewMemberId(), LocalDate.of(2000,1,1), MembershipType.ACTIVE, SwimmerAgeType.SENIOR);
        clubManagement.addMember(member1);
        FitnessSwimmer member2 = new FitnessSwimmer("Jørgen Leth2", clubManagement.getNewMemberId(), LocalDate.of(2000,1,1), MembershipType.ACTIVE, SwimmerAgeType.SENIOR);
        clubManagement.addMember(member2);
        FitnessSwimmer member3 = new FitnessSwimmer("Jørgen Leth3", clubManagement.getNewMemberId(), LocalDate.of(2000,1,1), MembershipType.ACTIVE, SwimmerAgeType.SENIOR);

        clubManagement.addMember(member3);

        //Assert
        assertEquals(1, member1.getMemberId());
        assertEquals(2, member2.getMemberId());
        assertEquals(3, member3.getMemberId());
    }
    @Test
    void testCreateAndAssignTrainingResult(){
        //Arrange
        FeeManagement fM = new FeeManagement();
        ClubManagement clubManagement = new ClubManagement(fM);
        delfin.domain.CompetetiveSwimmer swimmer = new delfin.domain.CompetetiveSwimmer("Jørgen Leth", clubManagement.getNewMemberId(), LocalDate.of(2000, 1,1), delfin.domain.MembershipType.ACTIVE, delfin.domain.SwimmerAgeType.SENIOR);
        //Act
        delfin.domain.Disciplin disciplin = delfin.domain.Disciplin.CRAWL;
        double resultTime;
    }
    @Test
    void testFitnessSwimmerToCompetetiveSwimmer() {
        //Arrange
        FeeManagement fM = new FeeManagement();
        ClubManagement clubManagement = new ClubManagement(fM);
        Member member1 = new FitnessSwimmer("Jabcob lassen", 1, LocalDate.of(1997,11,1), MembershipType.ACTIVE, SwimmerAgeType.SENIOR);
        clubManagement.addMember(member1);

        //Act
        Member expetedMember = clubManagement.fitnessSwimmerToCompetetiveSwimmer(1);

        //Assert
        assertInstanceOf(CompetetiveSwimmer.class, expetedMember);
    }
    @Test
    void testExpectedIncome() {
        //Arrange
        FeeManagement fM = new FeeManagement();
        ClubManagement clubManagement = new ClubManagement(fM);
        Member member1 = new FitnessSwimmer("Anders Andersersen", clubManagement.getNewMemberId(), LocalDate.of(2001,11,9), MembershipType.ACTIVE, SwimmerAgeType.SENIOR);
        Member member2 = new FitnessSwimmer("Alma Jensen", clubManagement.getNewMemberId(),LocalDate.of(1999,9,18), MembershipType.PASSIVE, SwimmerAgeType.SENIOR);
        clubManagement.addMember(member1);
        clubManagement.addMember(member2);
        fM.createFee(member1);
        fM.createFee(member2);

        //Act
        int actual = fM.expectedIncome();

        //Assert
        assertEquals(2100, actual);
    }
}
