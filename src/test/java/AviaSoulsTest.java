import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class AviaSoulsTest {
    @Test
    public void testSortTicketsByPrice() {
        AviaSouls manager = new AviaSouls();

        manager.add(new Ticket("Moscow", "Paris", 300, 10, 14));
        manager.add(new Ticket("Moscow", "Paris", 200, 12, 16));
        manager.add(new Ticket("Moscow", "Paris", 400, 14, 18));

        Ticket[] expected = {
                new Ticket("Moscow", "Paris", 200, 12, 16),
                new Ticket("Moscow", "Paris", 300, 10, 14),
                new Ticket("Moscow", "Paris", 400, 14, 18)
        };

        Ticket[] actual = manager.search("Moscow", "Paris");
        Assertions.assertArrayEquals(expected, actual);
    }
    @Test
    public void testComparatorByFlightTime() {
        AviaSouls manager = new AviaSouls();
        TicketTimeComparator timeComparator = new TicketTimeComparator();
        Ticket ticket1 = new Ticket("Moscow", "London", 300, 10, 13);
        Ticket ticket2 = new Ticket("Moscow", "London", 400, 10, 15);
        Ticket ticket3 = new Ticket("Moscow", "London", 200, 10, 12);

        Assertions.assertTrue(timeComparator.compare(ticket1, ticket2) < 0);
        Assertions.assertTrue(timeComparator.compare(ticket2, ticket3) > 0);
        Assertions.assertTrue(timeComparator.compare(ticket3, ticket1) < 0);

        Ticket ticket4 = new Ticket("Moscow", "London", 500, 14, 16);
        Assertions.assertEquals(0, timeComparator.compare(ticket3, ticket4));
    }
    @Test
    public void testSearchAndSortBy() {
        AviaSouls manager = new AviaSouls();
        TicketTimeComparator timeComparator = new TicketTimeComparator();

        // Создаем билеты с разным временем полета
        manager.add(new Ticket("Moscow", "Berlin", 300, 10, 16));
        manager.add(new Ticket("Moscow", "Berlin", 400, 10, 13));
        manager.add(new Ticket("Moscow", "Berlin", 200, 10, 18));
        manager.add(new Ticket("Moscow", "Paris", 250, 12, 15));

        Ticket[] expected = {
                new Ticket("Moscow", "Berlin", 400, 10, 13),
                new Ticket("Moscow", "Berlin", 300, 10, 16),
                new Ticket("Moscow", "Berlin", 200, 10, 18)
        };


        Ticket[] actual = manager.searchAndSortBy("Moscow", "Berlin", timeComparator);

        Assertions.assertArrayEquals(expected, actual);
    }
}
