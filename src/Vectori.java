
public class Vectori {

    Object[] mese = new Object[10];
    Object[] balansoare = new Object[10];

    public void initializare() {

        mese[0] = new MasaCafea(1, "Masa 1", "Lemn", "Maro",
                500, 100, 60, 45, "Rotunda", "Sticla");

        mese[1] = new MasaCafea(2, "Masa 2", "Lemn", "Negru",
                600, 110, 70, 50, "Patrata", "Lemn");

        mese[2] = new MasaCafea(3, "Masa 3", "Metal", "Alb",
                450, 90, 50, 40, "Rotunda", "Sticla");

        mese[3] = new MasaCafea(4, "Masa 4", "Lemn", "Gri",
                700, 120, 80, 55, "Dreptunghiulara", "Lemn");

        mese[4] = new MasaCafea(5, "Masa 5", "Metal", "Auriu",
                800, 100, 60, 45, "Oval", "Sticla");

        mese[5] = new MasaCafea(6, "Masa 6", "Lemn", "Alb",
                550, 95, 55, 42, "Rotunda", "Lemn");

        mese[6] = new MasaCafea(7, "Masa 7", "Metal", "Negru",
                650, 105, 65, 48, "Patrata", "Sticla");

        mese[7] = new MasaCafea(8, "Masa 8", "Lemn", "Maro",
                750, 115, 75, 52, "Dreptunghiulara", "Lemn");

        mese[8] = new MasaCafea(9, "Masa 9", "Metal", "Alb",
                900, 125, 85, 60, "Oval", "Sticla");

        mese[9] = new MasaCafea(10, "Masa 10", "Lemn", "Gri",
                400, 85, 45, 38, "Rotunda", "Lemn");


        balansoare[0] = new Balansoar(11, "Balansoar 1", "Lemn", "Maro",
                1000, 2, "Lemn", "Textil", false, 150);

        balansoare[1] = new Balansoar(12, "Balansoar 2", "Metal", "Negru",
                1200, 2, "Metal", "Piele", true, 180);

        balansoare[2] = new Balansoar(13, "Balansoar 3", "Lemn", "Alb",
                900, 1, "Lemn", "Textil", false, 120);

        balansoare[3] = new Balansoar(14, "Balansoar 4", "Metal", "Gri",
                1500, 2, "Metal", "Piele", true, 200);

        balansoare[4] = new Balansoar(15, "Balansoar 5", "Lemn", "Maro",
                1100, 2, "Lemn", "Textil", false, 160);

        balansoare[5] = new Balansoar(16, "Balansoar 6", "Metal", "Alb",
                1300, 1, "Metal", "Textil", true, 140);

        balansoare[6] = new Balansoar(17, "Balansoar 7", "Lemn", "Negru",
                1400, 2, "Lemn", "Piele", false, 190);

        balansoare[7] = new Balansoar(18, "Balansoar 8", "Metal", "Maro",
                1600, 2, "Metal", "Piele", true, 210);

        balansoare[8] = new Balansoar(19, "Balansoar 9", "Lemn", "Gri",
                950, 1, "Lemn", "Textil", false, 130);

        balansoare[9] = new Balansoar(20, "Balansoar 10", "Metal", "Negru",
                1700, 2, "Metal", "Piele", true, 220);
    }

    public void afisare() {

        System.out.println("Mese de cafea:");

        for (int i = 0; i < mese.length; i++) {
            System.out.println(mese[i]);
        }

        System.out.println("\nBalansoare:");

        for (int i = 0; i < balansoare.length; i++) {
            System.out.println(balansoare[i]);
        }
    }

    public static void main(String[] args) {

        Vectori v = new Vectori();

        v.initializare();
        v.afisare();
    }
}
