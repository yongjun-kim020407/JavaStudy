import java.util. *;
public class HashMapScoreEx{
    public static void main(String[] args){
        //이름과 점수를 저장할 HashMap 컬렉션 생성
        HashMap<String, Integer> scoreMap = new HashMap<String, Integer>();
        
        scoreMap.put("김은비", 97);
        scoreMap.put("하여린", 88);
        scoreMap.put("전아린", 98);
        scoreMap.put("이동건", 70);
        scoreMap.put("양승연", 99);

        Sysytem.our.println("HashMap요소의 개수: " + scoreMap.size());

        Set<String> keys = scoreMap.keySet(); // 모든 key를 가진 set 컬렉션 리턴
        Iterator<String> it = keys.iterator();
        
        while(is.hasNext()){
            String name = it.next();
            int score = scoreMap.get(name);
            System.out.println(name + " : " + score);
        }


    }
}