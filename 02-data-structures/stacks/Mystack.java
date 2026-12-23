class GStack<T> {  //제네릭 스택 선언, 제네릭 타입 T
    int tos ; 
    Object[] stck; // 스택에 요소를 저장할 공간 배열
    public GStack(){
        tos = 0;
        stck  = new Object[10];
    }
    public void push(T item){
        if(tos == 10) // 스택이 꽉차서 요소를 삽입 할 수 없음
            return;
        stck[tos++] = item;
    }
    public T pop(){
        if(tos == 0) // 스택이 비어있어 꺼낼 요소가 없음
            return null;
        tos--;
        return (T)stck[tos]; //타입 매개변수 타입으로 캐스팅
    }
}

public class Mystack{ 
    public static void main(String[] args){
        GStack<String> stringstack = new GStack<String>();

        stringstack.push("Seoul");
        stringstack.push("busan");
        stringstack.push("LA");

        for(int i = 0; i<3; i++){
            System.out.println(stringstack.pop());
        }
    
        GStack<Integer> intstack = new GStack<Integer>();
        
        intstack.push(1);
        intstack.push(3);
        intstack.push(5);

        for(int i = 0; i<3; i++){
            System.out.println(intstack.pop()); //intstack 스택에 있는 3개의 정수 팝 
        }
    
    }

}