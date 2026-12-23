
class ColorPoint2 extends Point{
    private String color;
    

    ColorPoint2(){
        this(0,0, "white");
    }
    
    ColorPoint2(int x, int y, String color){
        super(x,y);
        this.color = color;
    }
    ColorPoint2(int x , int y){
        this(100,100, "Black");
    }
    void set(String color){this.color = color;} 
    
    void set(int x, int y){
        move(x,y);
    }
    @Override
    public String toString(){
        return color + "색의 (" + getX() + "," + getY() + ")의 점"; 

    }
    
    double getDistance(ColorPoint2 a){
        double dx = a.getX() - getX();
        double dy = a.getY() - getY();

        return Math.sqrt(dx * dx + dy * dy);
    }

    public static void main(String[] args){
        ColorPoint2 zeroPoint = new ColorPoint2();
        System.out.println(zeroPoint.toString() + "입니다.");  
        
        ColorPoint2 cp = new ColorPoint2(10, 10, "RED");

        cp.set("BLUE");
        cp.set(10,20);
        System.out.println(cp.toString()+ "입니다.");
        ColorPoint2 thresholdPoint = new ColorPoint2(100, 100);
        System.out.println("cp에서 임계점까지의 거리는 " + cp.getDistance(thresholdPoint));


    }
}