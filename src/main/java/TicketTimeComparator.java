import java.util.Comparator;

public class TicketTimeComparator implements Comparator<Ticket> {

    @Override
    public int compare(Ticket t1, Ticket t2) {
        int timeForFirts = t1.getTimeTo() - t1.getTimeFrom();
        int timeForSecond = t2.getTimeTo() - t2.getTimeFrom();
        if (timeForFirts < timeForSecond) {
            return -1;
        } else if (timeForFirts > timeForSecond) {
            return 1;
        } else {
            return 0;
        }
    }
}