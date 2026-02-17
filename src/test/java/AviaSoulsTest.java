import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Comparator;

public class AviaSoulsTest {

    @Test

    public void testCompareTo() {
        AviaSouls aviaSouls = new AviaSouls();
        Ticket ticket1 = new Ticket("Tgn", "Rnd", 100, 10, 11);
        Ticket ticket2 = new Ticket("Tgn", "Rnd", 420, 12, 15);
        Ticket ticket3 = new Ticket("Tgn", "Rnd", 300, 16, 18);
        Ticket ticket4 = new Ticket("Tgn", "Rnd", 500, 14, 17);
        Ticket ticket5 = new Ticket("Msk", "Spb", 150, 9, 11);
        aviaSouls.add(ticket1);
        aviaSouls.add(ticket2);
        aviaSouls.add(ticket3);
        aviaSouls.add(ticket4);
        aviaSouls.add(ticket5);

        Ticket[] actual = aviaSouls.search("Tgn", "Rnd");
        Ticket[] expected = {ticket1, ticket3, ticket2, ticket4};

        Assertions.assertArrayEquals(expected, actual);

    }

    @Test
    public void testCompareToZero() {
        AviaSouls aviaSouls = new AviaSouls();
        Ticket ticket1 = new Ticket("Tgn", "Rnd", 100, 10, 11);
        Ticket ticket2 = new Ticket("Tgn", "Rnd", 420, 12, 15);
        Ticket ticket3 = new Ticket("Tgn", "Rnd", 300, 16, 18);
        Ticket ticket4 = new Ticket("Tgn", "Rnd", 500, 14, 17);
        Ticket ticket5 = new Ticket("Msk", "Spb", 150, 9, 11);
        aviaSouls.add(ticket1);
        aviaSouls.add(ticket2);
        aviaSouls.add(ticket3);
        aviaSouls.add(ticket4);
        aviaSouls.add(ticket5);

        Ticket[] actual = aviaSouls.search("Tgn", "Spb");
        Ticket[] expected = {};

        Assertions.assertArrayEquals(expected, actual);

    }

    @Test
    public void testCompareToOne() {
        AviaSouls aviaSouls = new AviaSouls();
        Ticket ticket1 = new Ticket("Tgn", "Rnd", 100, 10, 11);
        Ticket ticket2 = new Ticket("Tgn", "Rnd", 420, 12, 15);
        Ticket ticket3 = new Ticket("Tgn", "Rnd", 300, 16, 18);
        Ticket ticket4 = new Ticket("Tgn", "Rnd", 500, 14, 17);
        Ticket ticket5 = new Ticket("Msk", "Spb", 150, 9, 11);
        aviaSouls.add(ticket1);
        aviaSouls.add(ticket2);
        aviaSouls.add(ticket3);
        aviaSouls.add(ticket4);
        aviaSouls.add(ticket5);

        Ticket[] actual = aviaSouls.search("Msk", "Spb");
        Ticket[] expected = {ticket5};

        Assertions.assertArrayEquals(expected, actual);

    }

    @Test
    public void testComparator() {
        AviaSouls aviaSouls = new AviaSouls();
        Ticket ticket1 = new Ticket("Tgn", "Rnd", 100, 10, 11); // = 1
        Ticket ticket2 = new Ticket("Tgn", "Rnd", 420, 12, 15); // = 3
        Ticket ticket3 = new Ticket("Tgn", "Rnd", 300, 16, 18); // = 2
        Ticket ticket4 = new Ticket("Tgn", "Rnd", 500, 14, 17); // = 3
        Ticket ticket5 = new Ticket("Msk", "Spb", 150, 9, 11);
        aviaSouls.add(ticket1);
        aviaSouls.add(ticket2);
        aviaSouls.add(ticket3);
        aviaSouls.add(ticket4);
        aviaSouls.add(ticket5);
        Comparator<Ticket> comparator = new TicketTimeComparator();

        Ticket[] actual = aviaSouls.searchAndSortBy("Tgn", "Rnd", comparator);
        Ticket[] expected = {ticket1, ticket3, ticket2, ticket4};

        Assertions.assertArrayEquals(expected, actual);

    }


    @Test
    public void testComparatorZero() {
        AviaSouls aviaSouls = new AviaSouls();
        Ticket ticket1 = new Ticket("Tgn", "Rnd", 100, 10, 11); // = 1
        Ticket ticket2 = new Ticket("Tgn", "Rnd", 420, 12, 15); // = 3
        Ticket ticket3 = new Ticket("Tgn", "Rnd", 300, 16, 18); // = 2
        Ticket ticket4 = new Ticket("Tgn", "Rnd", 500, 14, 17); // = 3
        Ticket ticket5 = new Ticket("Msk", "Spb", 150, 9, 11);
        aviaSouls.add(ticket1);
        aviaSouls.add(ticket2);
        aviaSouls.add(ticket3);
        aviaSouls.add(ticket4);
        aviaSouls.add(ticket5);
        Comparator<Ticket> comparator = new TicketTimeComparator();

        Ticket[] actual = aviaSouls.searchAndSortBy("Tgn", "Msk", comparator);
        Ticket[] expected = {};

        Assertions.assertArrayEquals(expected, actual);

    }

    @Test
    public void testComparatorOne() {
        AviaSouls aviaSouls = new AviaSouls();
        Ticket ticket1 = new Ticket("Tgn", "Rnd", 100, 10, 11); // = 1
        Ticket ticket2 = new Ticket("Tgn", "Rnd", 420, 12, 15); // = 3
        Ticket ticket3 = new Ticket("Tgn", "Rnd", 300, 16, 18); // = 2
        Ticket ticket4 = new Ticket("Tgn", "Rnd", 500, 14, 17); // = 3
        Ticket ticket5 = new Ticket("Msk", "Spb", 150, 9, 11);
        aviaSouls.add(ticket1);
        aviaSouls.add(ticket2);
        aviaSouls.add(ticket3);
        aviaSouls.add(ticket4);
        aviaSouls.add(ticket5);
        Comparator<Ticket> comparator = new TicketTimeComparator();

        Ticket[] actual = aviaSouls.searchAndSortBy("Msk", "Spb", comparator);
        Ticket[] expected = {ticket5};

        Assertions.assertArrayEquals(expected, actual);
    }
}
