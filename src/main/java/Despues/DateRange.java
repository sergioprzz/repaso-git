package Despues;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class DateRange {

    private final LocalDate startDate;
    private final LocalDate endDate;

    public DateRange(LocalDate startDate, LocalDate endDate) {
        if (endDate.isBefore(startDate)) {
            throw new IllegalArgumentException("La fecha de fin no puede ser anterior a la de inicio ");
        }
        this.startDate = startDate;
        this.endDate = endDate;
    }
    public LocalDate getStartDate() {
        return startDate;
    }
    public LocalDate getEndDate() {
        return endDate;
    }
    public int days() {
        return (int) ChronoUnit.DAYS.between(getStartDate(), getEndDate());
    }

}
