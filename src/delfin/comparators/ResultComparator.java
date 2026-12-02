package delfin.comparators;

import delfin.domain.Result;

import java.util.Comparator;

public class ResultComparator implements Comparator<Result> {

    @Override
    public int compare(Result o1, Result o2) {
        return Integer.compare(o1.getResultTime().convertToMilliseconds(), o2.getResultTime().convertToMilliseconds());
    }
}
