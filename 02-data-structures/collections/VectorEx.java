import java.util.Vector;

public class VectorEx{
    public static void main(String[] args){
        Vector<Integer> v = new Vector<Integer>(); // 정수 값만 다루는 벡터 생성
        v.add(5);
        v.add(4);
        v.add(-1);

        v.add(2,100);

        System.out.println("벡터 내의 요소의 개수: " + v.size());
        System.out.println("벡터의 현재 용량: " +v.capacity()); //백터 용량 10
        
        // 모든 요소 정수 출력하기
        for(int i = 0; i<v.size(); i++){
            int j = v.get(i);
            System.out.println(j);
        }
        
        // 벡터 속의 모든 정수 더하기
        int sum = 0;
        for(int i = 0; i<v.size(); i++){
            int j = v.elemenAt(i);
            sum += j;
        }
        System.out.println("백터에 있는 정수 합: " + sum);
    }
}