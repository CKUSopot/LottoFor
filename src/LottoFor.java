import java.util.Scanner;
/**
 * 9. Używając instrukcji for() napisz program LottoFor, który wypisze liczby 6 liczb
 * losowych z przedziału od 1 do 49.
 */
public class LottoFor {
    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
        for (int i = 1; i < 7; i++){
           int los = (int) (Math.random() * 49 + 1);
            System.out.println("los = " + los);
        }
    }
}
