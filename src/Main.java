import java.util.Arrays;
import java.util.Collections;

public class Main {
    public static void main(String[] args) {

        int[] brojevi = new int[5];
        brojevi[0] = 1;
        brojevi[1] = 15;
        brojevi[2] = 9;
        brojevi[3] = 32;
        brojevi[4] = 22;
//        brojevi[5] = 32;

//        System.out.println(brojevi[2]); //naziv polja + index
        for (int i = 0; i < brojevi.length; i++) {
            System.out.println(brojevi[i]);

        }

        Arrays.sort(brojevi);
        Arrays.fill(brojevi, 3);


        for (int i : brojevi) {
            System.out.println(i);
        }


        //ispisati elemente polja unatrag korištenjem petlje for

    }
}