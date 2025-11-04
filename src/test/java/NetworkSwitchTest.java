import org.example.NetworkSwitch;
import org.example.Port;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;


public class NetworkSwitchTest {


    @Test
    @DisplayName("перевірка методу чи додаються вільні порти корректно")
    void testCheckedAddingPorts() {
        NetworkSwitch networkSwitch = new NetworkSwitch("1", 5);
        Port port = new Port("1-port");

        networkSwitch.addPort(port);

        assertEquals(1, networkSwitch.getFreePortsCount(), "Результат додавання невірний");
    }

    @Test
    @DisplayName("перевірка методу чи з'являться виключення при быльшому додаванні портів ніж можливо додати")
    void testCheckedAddingPortsMoreThanTotalPorts() {
        NetworkSwitch networkSwitch = new NetworkSwitch("1", 1);
        Port port1 = new Port("1-port");
        Port port2 = new Port("2-port");

        networkSwitch.addPort(port1);

        assertThrows(IllegalStateException.class, () -> {
            networkSwitch.addPort(port2);
        }, "Expected exception when adding the second port");
    }

    @Test
    @DisplayName("перевірка методу чи додаєються порти, коли немає можливості збільшувати кількіть портів")
    void testCheckedAddingPortsWhenTotalPortsIsEmpty() {
        NetworkSwitch networkSwitch = new NetworkSwitch("1", 0);
        Port port1 = new Port("1-port");
        assertThrows(IllegalStateException.class, () -> {
            networkSwitch.addPort(port1);
        }, "Expected exception when totalPort is 0");
    }
}