abstract class Box{
    protected int size; //현재 박스에 들어있는 재료의 양
    public Box(int size){
        this.size = size;

    }
    public boolean isEmpty(){ return size == 0; }
    public abstract boolezn consume(); //박스에 들어 있는 재료를 일정량 소비
    public abstract void print(); // 박스에 있는 양을 "*" 문자로 출력 

}

class Box