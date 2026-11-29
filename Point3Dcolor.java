class Point3Dcolor extends Point{
    private String color;
    private int z;


    
    Point3Dcolor(int x, int y, int z, String color){
        super(x, y);
        this.z = z;
        this.color = color;
    } 
    @Override
    public String toString(){
        return color + "(" + getX() + "," + getY() + "," + z + ")" + color + "점";
    }
   
    public void move(Point3Dcolor a){
        super.move(a.getX(), a.getY());
        this.z = a.z;
    }   
    public boolean equals(Point3Dcolor a){
        if(getX() == a.getX() && getY() == a.getY() && this.z == a.z && this.color.equals(a.color))
            return true;
        else
            return false;
    }
    public static void main(String[] args){
        Point3Dcolor p = new Point3Dcolor(10, 20, 30, "RED");
        System.out.println(p.toString() + "입니다.");

        Point3Dcolor q = new Point3Dcolor(1,2,3,"BLUE");
        p.move(q);
        System.out.println(p.toString() + "입니다.");
        Point3Dcolor r  = new Point3Dcolor(1,2,3,"RED");
        if(p.equals(r)) System.out.println("예");
        else System.out.println("아니오.");

    }
}