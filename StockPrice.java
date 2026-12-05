import java.util.*;

public class StockPrice{
    public static void main(String[] args){
        HashMap<String, Integer> map = new HashMap<>();
        Scanner scanner = new Scanner(System.in);

        System.out.println("주식 종목과 주가를 입력하세요 .");
        
        while(true){  // 따로 변수를 만들어서 저장하고 보냄 
            System.out.print("종목, 주가>>");
            String name = scanner.next();

            if(name.equals("그만"))
                break;

            int price = scanner.nextInt();
            map.put(name, price);
        }
        System.out.println("주가를 검색합니다.");

        while(true){
            System.out.print("종목 >> ");
            String name = scanner.next();

            if(name.equals("그만"))
                break;
            if(map.containsKey(name)){
                System.out.println(name + "의 주가는 " +map.get(name) + "원");
            }else{
                System.out.println(name + "은 없는 종목입니다.");
            }
        }
        scanner.close();
    }

}