import java.util.Vector;
import java.util.Scanner;

class GenericEx {
    public static void main(String[] args) {
        Vector<Integer> ps = new Vector<Integer>();
        Scanner scanner = new Scanner(System.in);

        int number;

        while (true) {
            number = scanner.nextInt();

            if (number == -1)
                break;

            ps.add(number);
        }
        int minor = ps.get(0);
        for(int i = 1; i<ps.size(); i++){
           
            if (minor > ps.get(i)){
                minor = ps.get(i);
            }
        }
        System.out.println(minor);
        scanner.close();
    }
}