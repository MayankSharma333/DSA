package qspiderJAVA;

public class BasicLoop {

        public static void main(String[] args) {

            // ==========================================
            //            DO - WHILE LOOP
            // ==========================================

            // 1. 1, 2, 3, 4, ... 10
            System.out.println("DO-WHILE 1: Numbers");
            int i = 1;
            do {
                System.out.print(i + " ");
                i++;
            } while (i <= 10);

            System.out.println("\n");

            // 2. a, b, c, d, e, ... z
            System.out.println("DO-WHILE 2: Alphabets");
            char ch = 'a';
            do {
                System.out.print(ch + " ");
                ch++;
            } while (ch <= 'z');

            System.out.println("\n");

            // 3. 1, 3, 5, 7, ... 19
            System.out.println("DO-WHILE 3: Odd Numbers");
            int odd = 1;
            do {
                System.out.print(odd + " ");
                odd += 2;
            } while (odd <= 19);

            System.out.println("\n");

            // 4. 100, 99, 98, ... 91
            System.out.println("DO-WHILE 4: Reverse Numbers");
            int num = 100;
            do {
                System.out.print(num + " ");
                num--;
            } while (num >= 91);

            System.out.println("\n");

            // 5. z, y, x, w, ... a
            System.out.println("DO-WHILE 5: Reverse Alphabets");
            char rev = 'z';
            do {
                System.out.print(rev + " ");
                rev--;
            } while (rev >= 'a');



            System.out.println("\n\n==========================================");



            // ==========================================
            //               WHILE LOOP
            // ==========================================

            // 1. Numbers
            System.out.println("WHILE 1: Numbers");
            i = 1;
            while (i <= 10) {
                System.out.print(i + " ");
                i++;
            }

            System.out.println("\n");

            // 2. Alphabets
            System.out.println("WHILE 2: Alphabets");
            ch = 'a';
            while (ch <= 'z') {
                System.out.print(ch + " ");
                ch++;
            }

            System.out.println("\n");

            // 3. Odd Numbers
            System.out.println("WHILE 3: Odd Numbers");
            odd = 1;
            while (odd <= 19) {
                System.out.print(odd + " ");
                odd += 2;
            }

            System.out.println("\n");

            // 4. Reverse Numbers
            System.out.println("WHILE 4: Reverse Numbers");
            num = 100;
            while (num >= 91) {
                System.out.print(num + " ");
                num--;
            }

            System.out.println("\n");

            // 5. Reverse Alphabets
            System.out.println("WHILE 5: Reverse Alphabets");
            rev = 'z';
            while (rev >= 'a') {
                System.out.print(rev + " ");
                rev--;
            }



            System.out.println("\n\n==========================================");



            // ==========================================
            //                FOR LOOP
            // ==========================================

            // 1. Numbers
            System.out.println("FOR 1: Numbers");
            for (i = 1; i <= 10; i++) {
                System.out.print(i + " ");
            }

            System.out.println("\n");

            // 2. Alphabets
            System.out.println("FOR 2: Alphabets");
            for (ch = 'a'; ch <= 'z'; ch++) {
                System.out.print(ch + " ");
            }

            System.out.println("\n");

            // 3. Odd Numbers
            System.out.println("FOR 3: Odd Numbers");
            for (odd = 1; odd <= 19; odd += 2) {
                System.out.print(odd + " ");
            }

            System.out.println("\n");

            // 4. Reverse Numbers
            System.out.println("FOR 4: Reverse Numbers");
            for (num = 100; num >= 91; num--) {
                System.out.print(num + " ");
            }

            System.out.println("\n");

            // 5. Reverse Alphabets
            System.out.println("FOR 5: Reverse Alphabets");
            for (rev = 'z'; rev >= 'a'; rev--) {
                System.out.print(rev + " ");
            }

            System.out.println();
        }
    }

