public class ControlFlow {
    static void main(String[] args) {
        System.out.println("=== IF / ELSE ===");

        int nilai = 85;

        if (nilai >= 90) {
            System.out.println("Grade A");
        } else if (nilai >= 80) {
            System.out.println("Grade B");
        } else if (nilai >= 70) {
            System.out.println("Grade C");
        } else {
            System.out.println("Grade D");
        }

        System.out.println("\n=== SWITCH ===");

        String hari = "Senin";

        switch (hari) {
            case "Senin":
                System.out.println("Awal pekan");
                break;
            case "Jumat":
                System.out.println("Hampir weekend!");
                break;
            default:
                System.out.println("Hari biasa");
        }

        System.out.println("\n--- Switch TANPA break (fall-through) ---");
        int angka = 1;
        switch (angka) {
            case 1:
                System.out.println("Satu");
            case 2:
                System.out.println("Dua");
                break;
            case 3:
                System.out.println("Tiga");
            case 4:
                System.out.println("Empat");
        }

        System.out.println("\n=== FOR LOOP ===");

        for (int i = 1; i < 5; i++) {
            System.out.println("Loop ke-" + i);
        }

        System.out.println("\n=== WHILE LOOP ===");

        int x = 1;
        while (x <= 5) {
            System.out.println("x = " + x);
            x++;
        }

        System.out.println("\n=== DO-WHILE LOOP ===");

        int y = 1;
        do {
            System.out.println("y = " + y);
            y++;
        } while (y <= 5);

        System.out.println("\n=== BREAK & CONTINUE ===");

        for (int i = 1; i <= 10; i++) {
            if (i % 2 == 0) continue;
            if (i > 7)      break;
            System.out.println(i);
        }
    }
}
