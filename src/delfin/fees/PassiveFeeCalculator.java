package delfin.fees;

import java.time.LocalDate;

public class PassiveFeeCalculator implements FeeCalculator {
    private int fee = 500;

    @Override
    public int calculateFee() {
        return fee;
    }

    @Override
    public LocalDate calculateDueDate(LocalDate date) {
        return LocalDate.of(date.getYear() + 1, 1, 1); //date.getYear()+1 tager aktuelle år og ligger 1 år til. Derefter dato 1/1
    }
}
