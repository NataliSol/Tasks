package org.example;

public class NetworkSwitchManager {
    public static void main(String[] args) {
        NetworkSwitch switch1 = new NetworkSwitch("SW-001", 24);

        // Додаємо порти
        for (int i = 1; i <= 5; i++) {
            switch1.addPort(new Port("port-" + i));
            System.out.println(i+" I");
        }

        // Підключаємо пристрої
        switch1.connectDevice("port-1", "Server-1");
        switch1.connectDevice("port-2", "PC-1");

        // Очікуємо 3 вільних порти (5 всього – 2 використаних)

        System.out.println("Вільних портів: " + switch1.getFreePortsCount());
        System.out.println(switch1.getFreePortsCount());
        System.out.println(switch1.getTotalPortsCount());

    }
}
