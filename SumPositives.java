import java.util.*;


public class SumPositives{
    private Vector<Integer> v = new Vector<Integer>(); // 멤버 변수 

    Scanner scanner = new Scanner(System.in);
    void read(){
        int r;
        while((r = scanner.nextInt()) != 0){  // 이거 틀렸음
            v.add(r);
        }
    }
    void changeToZero(){
        for(int i = 0;  i<v.size(); i++){
            if(v.get(i) < 0){
                v.set(i, 0);
            }
        }

    }
    void showAll(){
        for(int i = 0; i<v.size(); i++){
            System.out.print(v.get(i) + "  ");
        }
    }
    
    int add() {
        int sum = 0;
        for (int i = 0; i < v.size(); i++) {
            sum += v.get(i);
        }

        return sum;
    }


    public static void main(String[] args){
        SumPositives sp = new SumPositives();
        System.out.print("0이 입력될 때까지 정수 입력>> ");
        sp.read(); // 정수들을 입력받아 벡터에 저장 
        sp.changeToZero(); // 벡터 v에 저장된 음수들을 모두 0으로 변경 
        System.out.print("음수를 0으로 바꾸면");
        sp.showAll(); //벡터 v의 원소들을 모두 출력 
        System.out.println("양수들의 합은 " + sp.add());
    }
}